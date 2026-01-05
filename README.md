# AquaAddon

AquaAddon es un plugin de Spigot/Bukkit diseñado como una extensión para **AquaCore**. Su propósito principal es mejorar la experiencia de moderación añadiendo retroalimentación visual clara cuando un jugador es congelado (screenshared).

## 🧊 Características

### Efecto Visual de Congelación
Cuando un miembro del staff congela a un jugador (usando `/freeze`, `/ss`, o `/screenshare`), este addon automáticamente:
*   **Equipa un Bloque de Hielo**: Coloca un bloque de `PACKED_ICE` (Hielo Compacto) en la cabeza del jugador objetivo.

*   **Restauración Inteligente**:
    *   Guarda el casco original del jugador antes de aplicar el hielo.
    *   Restaura automáticamente el casco original cuando el jugador es descongelado o si se desconecta del servidor.

## 🛠️ Detalles Técnicos

*   **Dependencia**: Requiere **AquaCore** para funcionar (utiliza su API para verificar datos del jugador).
*   **Manejo de Eventos**:
    *   Intercepta los comandos de congelación para predecir cambios de estado y disparar un evento personalizado `FrozenChangeEvent`.
    *   Escucha este evento personalizado para aplicar/remover el efecto visual eficientemente sin necesidad de tareas repetitivas (polling/tasks).

## 🚀 ¿Por qué se hizo esto?

Este addon fue creado para resolver un problema común en servidores HCF/Practice donde los jugadores podrían no darse cuenta inmediatamente de que están congelados o podrían intentar cambiar piezas de armadura mientras están en un estado de pausa. Al bloquear la ranura del casco con un indicador visual distintivo (Hielo), se asegura:
1.  **Claridad**: El jugador y los que le rodean ven claramente el estado de congelación.

## 📦 Instalación

1.  Asegúrate de tener **AquaCore** instalado en tu servidor.
2.  descarga AquaAddon.jar del directorio **target** de este repositorio.
3.  Coloca el archivo `AquaAddon.jar` en tu carpeta `plugins`.
4.  Reinicia el servidor.

## 📝 Comandos Soportados
El addon detecta automáticamente el uso de:
*   `/freeze <jugador>`
*   `/ss <jugador>`
*   `/screenshare <jugador>`

---
*Desarrollado por _Santy02*
