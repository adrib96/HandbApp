package com.project.adrian.database;

import androidx.room.TypeConverter;

public class Converters {
    @TypeConverter
    public static String fromIntArray(int[] array) {
        if (array == null) return null;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    @TypeConverter
    public static int[] toIntArray(String value) {
        if (value == null || value.isEmpty()) return new int[0];
        String[] parts = value.split(",");
        int[] result = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                result[i] = Integer.parseInt(parts[i]);
            } catch (NumberFormatException e) {
                result[i] = 0;
            }
        }
        return result;
    }
}
