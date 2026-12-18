# ChronoStop

[![Minecraft](https://img.shields.io/badge/Minecraft-26.x%20(26.4)-brightgreen.svg)](https://www.minecraft.net/)
[![Loader](https://img.shields.io/badge/Loader-Fabric-blue.svg)](https://fabricmc.net/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Мод для **Minecraft (Fabric)**, добавляющий **Часы Остановки Времени** (`chronostop:time_stop_clock`).

---

## Возможности (RU)

- **Полная остановка времени на ПКМ:** использует встроенный `ServerTickRateManager.setFrozen(...)` — без хрупких миксинов. Замирают мобы, снаряды, падающие блоки, предметы, время суток, погода, редстоун и тики блоков, при этом игроки могут свободно двигаться и действовать.
- **Ванильная текстура и 64-кадровая анимация:** в Обычном мире циферблат вращается по времени суток (`daytime`) и замирает на месте при остановке времени, а в Незере и Энде крутится случайно, как ванильные часы.
- **Кастомные звуки переходов:**
  - `chronostop:time_freeze` — басовый спад, замедляющееся тиканье и кристальный хвост;
  - `chronostop:time_resume` — восходящий разгон, ускоряющееся тиканье и светлый аккорд.
- **Пауза музыки игры:** пока время остановлено, клиент ставит на паузу только категорию `SoundSource.MUSIC` и продолжает трек ровно с той же ноты после возобновления времени.
- **Отклик и защита от двойного клика:** кольцо частиц (`REVERSE_PORTAL` / `END_ROD`), сообщение над хотбаром и кулдаун 1 секунда.

### Крафт (3×3)

|   |   |   |
|---|---|---|
| Око Эндера | Эндерняк | Око Эндера |
| Эндерняк | Яйцо дракона | Эндерняк |
| Око Эндера | Эндерняк | Око Эндера |

### Установка

1. Установи **Fabric Loader** (`>= 0.19.0`) и **Fabric API**.
2. Положи `chronostop-fabric-26.x.jar` в папку `mods`.
3. Для работы на сервере установи этот же JAR и в папку `mods` сервера.

### Совместимость с версиями 26.x

В `fabric.mod.json` указан диапазон `"minecraft": ">=26.1"`, однако сборка скомпилирована и проверена на **Minecraft 26.4 (JDK 25)**. В версиях `26.1`–`26.3` возможны изменения внутренних API Mojang (`Player#sendOverlayMessage`, `CreativeModeTabEvents`), поэтому перед публикацией на старых 26.x рекомендуется проверить запуск или собрать отдельную версию через ветку/Stonecutter.

### Сборка из исходников

```bash
gradle build
```

Требуется **JDK 25** и **Gradle 9.8+**. Готовый файл появится в `build/libs/`.

---

## Features (EN)

- **Freeze & resume time with right-click** via vanilla `ServerTickRateManager.setFrozen(...)`. Mobs, projectiles, falling blocks, day/night cycle, weather, redstone, and block ticks freeze cleanly while players keep moving freely.
- **Vanilla-style 64-frame animated clock** (`chronostop:time_stop_clock`) crafted with Eyes of Ender, End Stone, and a Dragon Egg.
- **Custom OGG transition sounds** (`time_freeze`, `time_resume`) with subtitles.
- **Automatic background music pause** (`SoundSource.MUSIC` only) while time is frozen — resumes from the exact playback position.
- **Particles, overlay status, and 1s cooldown.**

### Recipe

```
E S E
S D S
E S E
```
`E` = Eye of Ender, `S` = End Stone, `D` = Dragon Egg.

### License

MIT © [fawwero](https://github.com/fawwero)
