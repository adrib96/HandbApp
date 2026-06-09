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
    FragmentMarcador fragmentMarcador=new FragmentMarcador();
    FragmentDatos fragmentDatos=new FragmentDatos();
    FragmentResumen fragmentResumen=new FragmentResumen();
    FragmentInsercion fragmentInsercion=new FragmentInsercion();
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
    Partido p;
    Activity_Partido ap=this;


    private SectionsPagerAdapter mSectionsPagerAdapter;


    private ViewPager mViewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partido);
        setupToolbar(R.id.toolbar, true);


        Activity_Partido ap=this;
        tv_nomlocal = (TextView) findViewById(R.id.tv_nomLocal);
        tv_nomvisitante = (TextView) findViewById(R.id.tv_nomVisitante);
        tv_resulLocal = (TextView) findViewById(R.id.tv_resulLocal);
        tv_resulVisitante = (TextView) findViewById(R.id.tv_resulVisitante);
        Partido p2;
        Partido ultimo = null;
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(
                            openFileInput("partidos.dat"));

            while (true) {
                p2 = (Partido) ois.readObject();
                arr.add(p2);
            }

        } catch (Exception ex) {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }

        if (!arr.isEmpty()) {
            p = arr.get(arr.size() - 1);

            if (p.equipoLocal) {
                if (tv_nomlocal != null) tv_nomlocal.setText("Tu Equipo");
                if (tv_nomvisitante != null) tv_nomvisitante.setText(p.nombreRival);
            } else {
                if (tv_nomlocal != null) tv_nomlocal.setText(p.nombreRival);
                if (tv_nomvisitante != null) tv_nomvisitante.setText("Tu Equipo");
            }
        }







        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        // Set up the ViewPager with the sections adapter.
        mViewPager = (ViewPager) findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);

        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabs);

        mViewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        tabLayout.addOnTabSelectedListener(new TabLayout.ViewPagerOnTabSelectedListener(mViewPager));

        final Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);


        crono=(Chronometer)findViewById(R.id.cronometro);

        layCrono=(LinearLayout)findViewById(R.id.crono);

        crono.setBase(SystemClock.elapsedRealtime());

        crono.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (parado == true) {
                    if (limiteAlcanzado == true) {
                        limiteAlcanzado = false;
                        v.cancel();
                        // Si hemos llegado a los 30 min, subimos el límite a los 60 min
                        if (tiempo >= 1800000 && tiempo < 3600000) {
                            MAXTIME = 3600000;
                        }
                    }
                    crono.setBase(SystemClock.elapsedRealtime() - tiempo);
                    crono.start();

                    parado = false;
                } else {
                    crono.stop();
                    tiempo = SystemClock.elapsedRealtime() - crono.getBase();

                    parado = true;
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

                tiempoActual=crono.getText().toString();
                long limite = SystemClock.elapsedRealtime() - crono.getBase();

                if(limite>MAXTIME+3000){
                    limite=0;
                    v.cancel();
                }
                if (limite>MAXTIME && limiteAlcanzado==false) {

                    v.vibrate(1500);
                    crono.stop();
                    limiteAlcanzado = true;
                }
            }
        });


    }

    private void mostrarDialogoAjusteTiempo() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_ajuste_tiempo, null);
        
        final NumberPicker npMinutos = dialogView.findViewById(R.id.np_minutos);
        final NumberPicker npSegundos = dialogView.findViewById(R.id.np_segundos);

        // Configurar rangos
        npMinutos.setMinValue(0);
        npMinutos.setMaxValue(60);
        npSegundos.setMinValue(0);
        npSegundos.setMaxValue(59);

        // Establecer valores actuales
        long tiempoActualMilis = parado ? tiempo : (SystemClock.elapsedRealtime() - crono.getBase());
        int minActuales = (int) (tiempoActualMilis / 1000) / 60;
        int segActuales = (int) (tiempoActualMilis / 1000) % 60;

        // Limitar a un máximo de 60:00 por si acaso
        if (minActuales >= 60) {
            minActuales = 60;
            segActuales = 0;
            npSegundos.setMaxValue(0);
        }

        npMinutos.setValue(minActuales);
        npSegundos.setValue(segActuales);

        // Listener para bloquear segundos si se selecciona el minuto 60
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
                        
                        // Ajustar el límite según el tiempo introducido
                        if (totalMilis < 1800000) {
                            MAXTIME = 1800000; // Primera parte
                        } else {
                            MAXTIME = 3600000; // Segunda parte
                        }

                        limiteAlcanzado = totalMilis >= MAXTIME;
                        
                        // Actualizar la variable tiempoActual con el nuevo tiempo formateado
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

        FragmentMarcador fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        fragmentMarcador.sumarLocal();
    }
    @Override
    public void golVisitante(){
        FragmentMarcador fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        fragmentMarcador.sumarVisitante();
    }


    public String obtenTiempo(){
        return tiempoActual;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_partido, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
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
            textView.setText(getString(R.string.section_format, getArguments().getInt(ARG_SECTION_NUMBER)));
            return rootView;
        }
    }

    public class SectionsPagerAdapter extends FragmentPagerAdapter {

        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            // getItem is called to instantiate the fragment for the given page.
            // Return a PlaceholderFragment (defined as a static inner class below).
            // return PlaceholderFragment.newInstance(position + 1);
            switch (position){
                case 0:

                    Bundle data = new Bundle();

                    data.putSerializable("partido",p);
                    data.putSerializable("activity",ap);
                    data.putSerializable("fragmentMarcador",fragmentMarcador);
                    data.putSerializable("fragmentDatos",fragmentDatos);
                    data.putSerializable("fragmentResumen",fragmentResumen);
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
            // Show 3 total pages.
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
