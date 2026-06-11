package com.project.adrian.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.ContextMenu;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;


import com.project.adrian.entities.Partido;
import com.project.adrian.interfaces.Comunicador;
import com.project.adrian.fragments.FragmentDatos;
import com.project.adrian.fragments.FragmentInsercion;
import com.project.adrian.fragments.FragmentMarcador;
import com.project.adrian.fragments.FragmentResumen;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Activity_Partido extends BaseActivity implements Serializable,Comunicador {
    public FragmentMarcador fragmentMarcador=new FragmentMarcador();
    public FragmentDatos fragmentDatos=new FragmentDatos();
    public FragmentResumen fragmentResumen=new FragmentResumen();
    public FragmentInsercion fragmentInsercion=new FragmentInsercion();
    TextView tv_resulLocal;
    TextView tv_resulVisitante;
    TextView tv_nomlocal;
    TextView tv_nomvisitante;



    String tiempoActual = "00:00";
    boolean parado=true;
    LinearLayout layCrono;
    Chronometer crono;
    long tiempo=0;
    long MAXTIME=1800000;// 30 minutos en milisegundos (30 * 60 * 1000)
    boolean limiteAlcanzado=false;
    ArrayList<Partido> arr=new ArrayList<>();
    public Partido p;
    public int partidoId;
    private com.project.adrian.database.AppDatabase db;
    private final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
    Activity_Partido ap=this;


    private SectionsPagerAdapter mSectionsPagerAdapter;


    private ViewPager mViewPager;

    public FragmentDatos getFragmentDatos() {
        Fragment f = getSupportFragmentManager().findFragmentByTag("android:switcher:" + R.id.container + ":" + 1);
        return (f instanceof FragmentDatos) ? (FragmentDatos) f : fragmentDatos;
    }

    public FragmentResumen getFragmentResumen() {
        Fragment f = getSupportFragmentManager().findFragmentByTag("android:switcher:" + R.id.container + ":" + 2);
        return (f instanceof FragmentResumen) ? (FragmentResumen) f : fragmentResumen;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partido);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);
        partidoId = getIntent().getIntExtra("partido_id", -1);

        executor.execute(new Runnable() {
            @Override
            public void run() {
                if (partidoId != -1) {
                    p = db.partidoDao().getById(partidoId);
                }
                
                if (p == null) {
                    java.util.List<Partido> partidos = db.partidoDao().getAll();
                    if (!partidos.isEmpty()) {
                        p = partidos.get(0);
                        partidoId = p.id;
                    }
                }

                if (p != null) {
                    java.util.List<com.project.adrian.entities.Jugador> equipo = db.jugadorDao().getJugadoresByPartido(partidoId);
                    p.setEquipo(new ArrayList<>(equipo));
                }

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (p != null) {
                            fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
                            if (fragmentMarcador != null && fragmentMarcador.getView() != null) {
                                tv_nomlocal = fragmentMarcador.getView().findViewById(R.id.tv_nomLocal);
                                tv_nomvisitante = fragmentMarcador.getView().findViewById(R.id.tv_nomVisitante);
                                tv_resulLocal = fragmentMarcador.getView().findViewById(R.id.tv_resulLocal);
                                tv_resulVisitante = fragmentMarcador.getView().findViewById(R.id.tv_resulVisitante);
                                crono = fragmentMarcador.getView().findViewById(R.id.cronometro);
                                layCrono = fragmentMarcador.getView().findViewById(R.id.crono);

                                if (p.equipoLocal) {
                                    if (tv_nomlocal != null) tv_nomlocal.setText("Tu Equipo");
                                    if (tv_nomvisitante != null) tv_nomvisitante.setText(p.nombreRival);
                                } else {
                                    if (tv_nomlocal != null) tv_nomlocal.setText(p.nombreRival);
                                    if (tv_nomvisitante != null) tv_nomvisitante.setText("Tu Equipo");
                                }
                                
                                setupCronometroLogic();
                            }
                            setupViewPager();
                        }
                    }
                });
            }
        });

        final Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);
    }

    private void setupCronometroLogic() {
        final Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        if (crono != null) {
            crono.setBase(SystemClock.elapsedRealtime());

            crono.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (parado) {
                        if (limiteAlcanzado) {
                            limiteAlcanzado = false;
                            v.cancel();
                            if (tiempo >= MAXTIME) {
                                MAXTIME += 1800000; // Aumentar 30 min (siguiente periodo o prórroga)
                            }
                        }
                        crono.setBase(SystemClock.elapsedRealtime() - tiempo);
                        crono.start();
                        parado = false;
                    } else {
                        crono.stop();
                        tiempo = SystemClock.elapsedRealtime() - crono.getBase();
                        parado = true;
                        tiempoActual = obtenTiempo(); // Asegurar que tiempoActual esté al día al parar
                    }
                }
            });

            crono.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    mostrarDialogoAjusteTiempo();
                    return true;
                }
            });

            crono.setOnChronometerTickListener(new Chronometer.OnChronometerTickListener() {
                @Override
                public void onChronometerTick(Chronometer chronometer) {
                    tiempoActual = crono.getText().toString();
                    long limite = SystemClock.elapsedRealtime() - crono.getBase();

                    if (limite > MAXTIME + 3000) {
                        v.cancel();
                    }
                    if (limite > MAXTIME && !limiteAlcanzado) {
                        v.vibrate(1500);
                        crono.stop();
                        limiteAlcanzado = true;
                        parado = true;
                        tiempo = limite;
                    }
                }
            });
        }
    }

    private void setupViewPager() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        mViewPager = (ViewPager) findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);
        mViewPager.setOffscreenPageLimit(2);

        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabs);
        if (tabLayout != null) {
            mViewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
            tabLayout.addOnTabSelectedListener(new TabLayout.ViewPagerOnTabSelectedListener(mViewPager));
        }
    }

    private void mostrarDialogoAjusteTiempo() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_ajuste_tiempo, null);
        
        final NumberPicker npMinutos = dialogView.findViewById(R.id.np_minutos);
        final NumberPicker npSegundos = dialogView.findViewById(R.id.np_segundos);

        npMinutos.setMinValue(0);
        npMinutos.setMaxValue(60);
        npSegundos.setMinValue(0);
        npSegundos.setMaxValue(59);

        long tiempoActualMilis = parado ? tiempo : (SystemClock.elapsedRealtime() - crono.getBase());
        int minActuales = (int) (tiempoActualMilis / 1000) / 60;
        int segActuales = (int) (tiempoActualMilis / 1000) % 60;

        if (minActuales >= 60) {
            minActuales = 60;
            segActuales = 0;
            npSegundos.setMaxValue(0);
        }

        npMinutos.setValue(minActuales);
        npSegundos.setValue(segActuales);

        npMinutos.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                if (newVal == 60) {
                    npSegundos.setValue(0);
                    npSegundos.setMaxValue(0);
                } else {
                    if (npSegundos.getMaxValue() == 0) {
                        npSegundos.setMaxValue(59);
                    }
                }
            }
        });

        builder.setView(dialogView)
                .setTitle("Establecer tiempo")
                .setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int id) {
                        int minutos = npMinutos.getValue();
                        int segundos = npSegundos.getValue();

                        long totalMilis = (minutos * 60L + segundos) * 1000L;

                        crono.stop();
                        crono.setBase(SystemClock.elapsedRealtime() - totalMilis);
                        tiempo = totalMilis;
                        parado = true;
                        
                        if (totalMilis < 1800000) {
                            MAXTIME = 1800000;
                        } else {
                            MAXTIME = 3600000;
                        }

                        limiteAlcanzado = totalMilis >= MAXTIME;
                        tiempoActual = String.format("%02d:%02d", minutos, segundos);
                        
                        if (!limiteAlcanzado) {
                            ((Vibrator) getSystemService(VIBRATOR_SERVICE)).cancel();
                        }
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public void golLocal(){
        if (p != null) p.marcadorLocal++;
        FragmentMarcador fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        if (fragmentMarcador != null) fragmentMarcador.sumarLocal();
    }
    @Override
    public void golVisitante(){
        if (p != null) p.marcadorVisitante++;
        FragmentMarcador fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        if (fragmentMarcador != null) fragmentMarcador.sumarVisitante();
    }


    public String obtenTiempo(){
        if (crono == null) return tiempoActual;
        long currentMilis = parado ? tiempo : (SystemClock.elapsedRealtime() - crono.getBase());
        int minutes = (int) (currentMilis / 1000) / 60;
        int seconds = (int) (currentMilis / 1000) % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_partido, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    public static class PlaceholderFragment extends Fragment {

        private static final String ARG_SECTION_NUMBER = "section_number";

        public PlaceholderFragment() {
        }


        public static PlaceholderFragment newInstance(int sectionNumber) {
            PlaceholderFragment fragment = new PlaceholderFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_SECTION_NUMBER, sectionNumber);
            fragment.setArguments(args);
            return fragment;
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            View rootView = inflater.inflate(R.layout.fragment_partido, container, false);
            TextView textView = (TextView) rootView.findViewById(R.id.section_label);
            if (textView != null) textView.setText(getString(R.string.section_format, getArguments().getInt(ARG_SECTION_NUMBER)));
            return rootView;
        }
    }

    public class SectionsPagerAdapter extends FragmentPagerAdapter {

        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            switch (position){
                case 0:
                    Bundle data = new Bundle();
                    data.putSerializable("partido",p);
                    // No pasamos fragmentos ni la propia actividad por serializable, se acceden vía getActivity()
                    fragmentInsercion.setArguments(data);
                    return fragmentInsercion;
                case 1:
                    return fragmentDatos;
                case 2:
                    return fragmentResumen;
            }
            return null;
        }

        @Override
        public int getCount() {
            return 3;
        }

        @Override
        public CharSequence getPageTitle(int position){
            switch (position){
                case 0:
                    return "Insercion";
                case 1:
                    return "Datos";
                case 2:
                    return "Resumen";
            }
            return null;
        }

    }
}
