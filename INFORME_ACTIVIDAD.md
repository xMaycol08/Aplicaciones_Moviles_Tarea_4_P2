# Informe de actividad: diseño y pruebas del control de gastos

## Cambios realizados

Se mejoró la presentación de la aplicación y del widget mediante los archivos XML de diseño, los recursos de color y la configuración del tamaño del widget. Los ingresos se muestran en verde, los gastos en rojo y el saldo con mayor énfasis visual.

Se conservaron los IDs existentes. No se modificaron archivos Java, clases, preferencias ni dependencias.

## Pruebas realizadas

- **Ingreso:** al registrar $100.00, el saldo y el total de ingresos quedaron en $100.00.
- **Gasto:** al registrar $35.50, el saldo quedó en $64.50 y el total de gastos en $35.50.
- **Validación:** al intentar registrar un monto vacío, apareció el aviso «Ingresa un monto válido» y los totales no cambiaron.
- **Persistencia:** después de cerrar y volver a abrir la aplicación, se conservaron el saldo y los totales.
- **Reinicio:** saldo, ingresos y gastos volvieron a $0.00.
- **Widget:** se agregó a la pantalla de inicio; después de registrar un ingreso de $25.75, mostró ese saldo y total. El botón «Abrir aplicación» abrió la app.
- **Compilación y pruebas automatizadas:** `test`, `connectedDebugAndroidTest` y `assembleDebug` finalizaron correctamente.

## Evidencias

### Aplicación

La captura muestra el saldo de $64.50, ingresos de $100.00 y gastos de $35.50.

![Pantalla de la aplicación](evidencias/app.png)

### Widget en la pantalla de inicio

La captura muestra el widget actualizado después de registrar un ingreso de $25.75.

![Widget de gastos en la pantalla de inicio](evidencias/widget.png)
