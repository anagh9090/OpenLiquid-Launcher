package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18463k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f18464l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f18465m;

    public /* synthetic */ A(Context context, int i6, int i7) {
        this.f18463k = i7;
        this.f18464l = context;
        this.f18465m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18463k) {
            case 0:
                this.f18464l.getSharedPreferences("countdown_widget_prefs", 0).edit().remove("countdown_data_" + this.f18465m).apply();
                return;
            case 1:
                this.f18464l.getSharedPreferences("notes_widget_prefs", 0).edit().remove("notes_data_" + this.f18465m).apply();
                return;
            default:
                this.f18464l.getSharedPreferences("world_clock_widget_prefs", 0).edit().remove("world_clock_slots_" + this.f18465m).apply();
                return;
        }
    }
}
