package com.example.aplicaciones_moviles_tarea_4_p2;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

public class GastosWidget extends AppWidgetProvider {

    @Override
    public void onUpdate(
            Context context,
            AppWidgetManager manager,
            int[] appWidgetIds) {

        // Actualizar cada widget instalado
        for (int widgetId : appWidgetIds) {
            actualizarWidget(context, manager, widgetId);
        }
    }

    public static void actualizarWidget(
            Context context,
            AppWidgetManager manager,
            int widgetId) {

        // Recuperar el saldo guardado
        SharedPreferences preferencias =
                context.getSharedPreferences(
                        "datos_widget",
                        Context.MODE_PRIVATE
                );

        float saldo = preferencias.getFloat("saldo", 0f);
        float totalIngresos = preferencias.getFloat("total_ingresos", 0f);
        float totalGastos = preferencias.getFloat("total_gastos", 0f);

        // Construir el widget
        RemoteViews views = new RemoteViews(
                context.getPackageName(),
                R.layout.widget_gastos
        );

        // Mostrar el saldo
        views.setTextViewText(
                R.id.txtSaldoWidget,
                "Saldo: $" + String.format("%.2f", saldo)
        );
        views.setTextViewText(
                R.id.txtIngresosWidget,
                "Ingresos: $" + String.format("%.2f", totalIngresos)
        );
        views.setTextViewText(
                R.id.txtGastosWidget,
                "Gastos: $" + String.format("%.2f", totalGastos)
        );

        // Abrir la aplicación
        Intent intent = new Intent(
                context,
                MainActivity.class
        );

        PendingIntent pendingIntent =
                PendingIntent.getActivity(
                        context,
                        widgetId,
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT
                                | PendingIntent.FLAG_IMMUTABLE
                );

        // Asociar la acción al botón y al contenedor
        views.setOnClickPendingIntent(
                R.id.btnAbrirWidget,
                pendingIntent
        );

        views.setOnClickPendingIntent(
                R.id.widgetContainer,
                pendingIntent
        );

        // Actualizar el widget en Android
        manager.updateAppWidget(widgetId, views);
    }
}
