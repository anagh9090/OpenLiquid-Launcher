package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnLongClickListenerC1598a implements View.OnLongClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18825k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View.OnLongClickListener f18826l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ D3.d f18827m;

    public /* synthetic */ ViewOnLongClickListenerC1598a(D3.d dVar, View.OnLongClickListener onLongClickListener, int i6) {
        this.f18825k = i6;
        this.f18827m = dVar;
        this.f18826l = onLongClickListener;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f18826l;
        D3.d dVar = this.f18827m;
        switch (this.f18825k) {
            case 0:
                int i6 = AnalogClockWidget_2x2.f18466p1;
                AnalogClockWidget_2x2 analogClockWidget_2x2 = (AnalogClockWidget_2x2) dVar;
                analogClockWidget_2x2.getClass();
                return onLongClickListener.onLongClick(analogClockWidget_2x2);
            case 1:
                int i7 = BaseWeatherWidget.f18502y1;
                BaseWeatherWidget baseWeatherWidget = (BaseWeatherWidget) dVar;
                baseWeatherWidget.getClass();
                return onLongClickListener.onLongClick(baseWeatherWidget);
            case 2:
                int i8 = BatteryWidget.f18522I1;
                BatteryWidget batteryWidget = (BatteryWidget) dVar;
                batteryWidget.getClass();
                return onLongClickListener.onLongClick(batteryWidget);
            case 3:
                int i9 = CalendarWidget.f18558J1;
                CalendarWidget calendarWidget = (CalendarWidget) dVar;
                calendarWidget.getClass();
                return onLongClickListener.onLongClick(calendarWidget);
            case 4:
                int i10 = CountdownWidget.f18596r1;
                CountdownWidget countdownWidget = (CountdownWidget) dVar;
                countdownWidget.getClass();
                return onLongClickListener.onLongClick(countdownWidget);
            case 5:
                int i11 = DigitalClockWidget_2x2.f18612p1;
                DigitalClockWidget_2x2 digitalClockWidget_2x2 = (DigitalClockWidget_2x2) dVar;
                digitalClockWidget_2x2.getClass();
                return onLongClickListener.onLongClick(digitalClockWidget_2x2);
            case 6:
                int i12 = MusicWidget.f18705v1;
                MusicWidget musicWidget = (MusicWidget) dVar;
                musicWidget.getClass();
                return onLongClickListener.onLongClick(musicWidget);
            case 7:
                int[] iArr = NotesWidget.f18737r1;
                NotesWidget notesWidget = (NotesWidget) dVar;
                notesWidget.getClass();
                return onLongClickListener.onLongClick(notesWidget);
            default:
                int i13 = PhotoWidget.f18762k1;
                PhotoWidget photoWidget = (PhotoWidget) dVar;
                photoWidget.getClass();
                return onLongClickListener.onLongClick(photoWidget);
        }
    }
}
