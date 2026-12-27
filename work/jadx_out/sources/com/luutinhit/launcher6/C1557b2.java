package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHostView;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;

/* renamed from: com.luutinhit.launcher6.b2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1557b2 extends AbstractC1584i1 {

    /* renamed from: B, reason: collision with root package name */
    public int f17833B;

    /* renamed from: C, reason: collision with root package name */
    public ComponentName f17834C;

    /* renamed from: D, reason: collision with root package name */
    public int f17835D;

    /* renamed from: F, reason: collision with root package name */
    public boolean f17837F;

    /* renamed from: E, reason: collision with root package name */
    public int f17836E = -1;

    /* renamed from: G, reason: collision with root package name */
    public AppWidgetHostView f17838G = null;

    public C1557b2(int i6, ComponentName componentName) {
        this.f17833B = -1;
        if (i6 == -100) {
            this.f18358l = 5;
        } else {
            this.f18358l = 4;
        }
        this.f17833B = i6;
        this.f17834C = componentName;
        this.f18363q = -1;
        this.f18364r = -1;
        this.f18356A = com.luutinhit.launcher6.compat.q.b();
        this.f17835D = 0;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final void d(Context context, ContentValues contentValues) {
        super.d(context, contentValues);
        contentValues.put("appWidgetId", Integer.valueOf(this.f17833B));
        contentValues.put("appWidgetProvider", this.f17834C.flattenToString());
        contentValues.put("restored", Integer.valueOf(this.f17835D));
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final void e() {
        this.f17838G = null;
    }

    public final boolean f(int i6) {
        if ((this.f17835D & i6) == i6) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (this.f17833B != -100 && this.f18358l != 5) {
            return false;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        return "AppWidget(id=" + Integer.toString(this.f17833B) + ")";
    }
}
