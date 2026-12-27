package com.luutinhit.launcher6;

import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f17372a = new HashMap(24);

    static {
        a(DigitalClockWidget_2x2.class, "Clock", R.drawable.sample_digital_clock_widget, R.layout.widget_digital_clock_2x2, 2);
        a(AnalogClockWidget_2x2.class, "Clock", R.drawable.sample_clock_widget, R.layout.widget_analog_clock_2x2, 2);
        a(BatteryWidget2x2.class, "Battery", R.drawable.sample_battery_widget, R.layout.widget_battery_2x2, 2);
        a(WeatherWidget.class, "Weather", R.drawable.sample_weather_widget, R.layout.widget_weather_2x4, 4);
        a(WeatherWidget_2x2.class, "Weather", R.drawable.sample_weather_widget, R.layout.widget_weather_2x2, 2);
        a(CalendarWidget_2x2.class, "Calendar", R.drawable.sample_calendar_widget, R.layout.widget_calendar_2x2, 2);
        a(FavoriteContactWidget.class, "Favorites", R.drawable.sample_contact_favorite, R.layout.widget_favorite_contact_2x4, 4);
        a(PhotoWidget_2x2.class, "Photo", R.drawable.sample_photo_widget, R.layout.widget_photo_2x2, 2);
        a(AppSuggestionsWidget.class, "Suggestions", R.drawable.sample_app_suggestions, R.layout.widget_suggestion_2x4, 4);
        a(AppSuggestionsWidget_2x2.class, "Suggestions", R.drawable.sample_app_suggestions_2x2, R.layout.widget_suggestion_2x2, 2);
        a(MusicWidget_2x2.class, "Music", R.drawable.sample_music_2x2, R.layout.widget_music_2x2, 2);
        a(MusicWidget_4x2.class, "Music", R.drawable.sample_music_4x2, R.layout.widget_music_4x2, 4);
        a(BatteryWidget_4x2.class, "Battery", R.drawable.sample_battery_4x2, R.layout.widget_battery_4x2, 4);
        a(CalendarWidget.class, "Calendar", R.drawable.sample_calendar_4x2, R.layout.widget_calendar_2x4, 4);
        a(PhotoWidget_4x2.class, "Photo", R.drawable.sample_photo_4x2, R.layout.widget_photo_4x2, 4);
        a(NotesWidget_2x2.class, "Notes", R.drawable.sample_notes_2x2, R.layout.widget_notes_2x2, 2);
        a(NotesWidget_4x2.class, "Notes", R.drawable.sample_notes_4x2, R.layout.widget_notes_4x2, 4);
        a(CountdownWidget_2x2.class, "Countdown", R.drawable.sample_countdown_2x2, R.layout.widget_countdown_2x2, 2);
        a(CountdownWidget_4x2.class, "Countdown", R.drawable.sample_countdown_4x2, R.layout.widget_countdown_4x2, 4);
        a(WorldClockWidget_4x2.class, "World Clock", R.drawable.sample_world_clock_4x2, R.layout.widget_world_clock_4x2, 4);
    }

    public static void a(Class cls, String str, int i6, int i7, int i8) {
        T t5 = new T(cls, str, i6, i7, i8);
        f17372a.put(t5.f17353a, t5);
    }
}
