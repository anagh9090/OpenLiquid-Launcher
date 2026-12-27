package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class V1 extends AppWidgetHost {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f17383a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17384b;

    /* renamed from: c, reason: collision with root package name */
    public final Launcher f17385c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f17386d;

    public V1(Launcher launcher) {
        super(launcher, 1024);
        this.f17383a = new ArrayList();
        this.f17384b = -1;
        this.f17386d = false;
        this.f17385c = launcher;
    }

    public final void a() {
        this.f17386d = false;
        clearViews();
    }

    public final AppWidgetHostView b(Context context, int i6, C1561c2 c1561c2) {
        if (c1561c2.f17849k) {
            try {
                C1553a2 c1553a2 = new C1553a2(context);
                c1553a2.setAppWidget(i6, c1561c2);
                View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(((AppWidgetProviderInfo) c1561c2).initialLayout, (ViewGroup) c1553a2, false);
                c1553a2.prepareView(inflate);
                c1553a2.addView(inflate);
                c1553a2.q();
                c1553a2.setPadding(0, 0, 0, 0);
                return c1553a2;
            } catch (Throwable unused) {
                Objects.toString(((AppWidgetProviderInfo) c1561c2).provider);
                c1561c2.f17849k = false;
                try {
                    return createView(context, i6, c1561c2);
                } catch (Exception unused2) {
                    return new C1553a2(context);
                }
            }
        }
        return createView(context, i6, c1561c2);
    }

    @Override // android.appwidget.AppWidgetHost
    public final AppWidgetHostView onCreateView(Context context, int i6, AppWidgetProviderInfo appWidgetProviderInfo) {
        if (i6 == this.f17384b) {
            return new C1553a2(context);
        }
        return new C1553a2(context);
    }

    @Override // android.appwidget.AppWidgetHost
    public final void onProviderChanged(int i6, AppWidgetProviderInfo appWidgetProviderInfo) {
        C1561c2 c6 = C1561c2.c(this.f17385c, appWidgetProviderInfo);
        super.onProviderChanged(i6, c6);
        c6.d();
    }

    @Override // android.appwidget.AppWidgetHost
    public final void onProvidersChanged() {
        ArrayList arrayList = this.f17383a;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                ((Runnable) obj).run();
            }
        }
        if (f3.f18255h) {
            this.f17385c.notifyWidgetProvidersChanged();
        }
    }

    @Override // android.appwidget.AppWidgetHost
    public final void startListening() {
        try {
            super.startListening();
            this.f17386d = true;
        } catch (Throwable unused) {
            this.f17386d = false;
        }
    }

    @Override // android.appwidget.AppWidgetHost
    public final void stopListening() {
        this.f17386d = false;
        try {
            super.stopListening();
        } catch (Throwable unused) {
        }
        clearViews();
    }
}
