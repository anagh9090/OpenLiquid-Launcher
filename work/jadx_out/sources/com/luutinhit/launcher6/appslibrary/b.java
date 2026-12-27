package com.luutinhit.launcher6.appslibrary;

import com.luutinhit.launcherios.activity.LiquidGlassConfigActivity;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17658k;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f17658k) {
            case 0:
                Thread thread = new Thread(runnable, "AppsLibAtlasWorker");
                thread.setDaemon(true);
                return thread;
            case 1:
                int i6 = LiquidGlassConfigActivity.f19805r1;
                Thread thread2 = new Thread(runnable, "LiquidGlassConfigBlur");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                int i7 = PopularThemesActivity.f20371k0;
                Thread thread3 = new Thread(runnable, "PopularThemesWorker");
                thread3.setDaemon(true);
                return thread3;
            case 3:
                int i8 = ThemeStudioActivity.f20401L0;
                Thread thread4 = new Thread(runnable, "ThemeStudioWorker");
                thread4.setDaemon(true);
                return thread4;
            case 4:
                Thread thread5 = new Thread(runnable, "WeatherCrossProcessSync");
                thread5.setPriority(4);
                return thread5;
            case 5:
                Thread thread6 = new Thread(runnable, "WeatherIconMigration");
                thread6.setPriority(1);
                return thread6;
            case 6:
                Thread thread7 = new Thread(runnable, "LiquidGlassOverlayWorker");
                thread7.setDaemon(true);
                return thread7;
            case 7:
                Thread thread8 = new Thread(runnable, "LiveGlassRegionWorker");
                thread8.setDaemon(true);
                return thread8;
            default:
                Thread thread9 = new Thread(runnable, "IconStyleWorker");
                thread9.setDaemon(true);
                thread9.setPriority(4);
                return thread9;
        }
    }
}
