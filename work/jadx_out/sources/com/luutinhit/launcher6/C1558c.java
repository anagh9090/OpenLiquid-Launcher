package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.os.HandlerThread;
import com.google.android.gms.internal.ads.RunnableC0978n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: com.luutinhit.launcher6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1558c extends AbstractC1584i1 {

    /* renamed from: B, reason: collision with root package name */
    public final Intent f17839B;

    /* renamed from: C, reason: collision with root package name */
    public Bitmap f17840C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f17841D;

    /* renamed from: E, reason: collision with root package name */
    public final ComponentName f17842E;

    /* renamed from: F, reason: collision with root package name */
    public final ApplicationInfo f17843F;

    /* renamed from: G, reason: collision with root package name */
    public final int f17844G;

    /* renamed from: H, reason: collision with root package name */
    public int f17845H;

    public C1558c(Context context, com.luutinhit.launcher6.compat.f fVar, com.luutinhit.launcher6.compat.q qVar, X0 x02) {
        this(context, fVar, qVar, x02, com.luutinhit.launcher6.compat.r.e(context).j(qVar));
    }

    public static void f(ArrayList arrayList) {
        arrayList.size();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C1558c c1558c = (C1558c) obj;
            Objects.toString(c1558c.f18371y);
            Objects.toString(c1558c.f17840C);
            c1558c.f17842E.getPackageName();
        }
    }

    public static int g(com.luutinhit.launcher6.compat.f fVar) {
        int i6 = fVar.a().flags;
        if ((i6 & 1) == 0) {
            if ((i6 & 128) != 0) {
                return 3;
            }
            return 1;
        }
        return 0;
    }

    public static Intent h(Context context, com.luutinhit.launcher6.compat.f fVar, com.luutinhit.launcher6.compat.q qVar) {
        return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(fVar.b()).setFlags(270532608).putExtra("profile", com.luutinhit.launcher6.compat.r.e(context).f(qVar));
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final Intent b() {
        return this.f17839B;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final boolean c() {
        if (this.f17845H != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.i1, java.lang.Object, com.luutinhit.launcher6.W2] */
    public final W2 i() {
        ?? obj = new Object();
        obj.f18357k = -1L;
        obj.f18359m = -1L;
        obj.f18360n = -1L;
        obj.f18361o = -1;
        obj.f18362p = -1;
        obj.f18363q = 1;
        obj.f18364r = 1;
        obj.f18365s = 1;
        obj.f18366t = 1;
        obj.f18367u = 0;
        obj.f18369w = 0;
        obj.f18370x = false;
        obj.a(this);
        HandlerThread handlerThread = LauncherModel.f17119A;
        Objects.toString(obj);
        LauncherModel.A(new RunnableC0978n(obj.f18357k, (AbstractC1584i1) obj, new Throwable().getStackTrace()));
        obj.f17434H = 0;
        obj.f17437K = 0;
        obj.f18371y = f3.J(this.f18371y);
        obj.f17428B = new Intent(this.f17839B);
        obj.f17429C = false;
        obj.f17437K = this.f17844G;
        obj.f17434H = this.f17845H;
        return obj;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        return "ApplicationInfo(title=" + ((Object) this.f18371y) + " id=" + this.f18357k + " type=" + this.f18358l + " container=" + this.f18359m + " screen=" + this.f18360n + " cellX=" + this.f18361o + " cellY=" + this.f18362p + " spanX=" + this.f18363q + " spanY=" + this.f18364r + " dropPos=" + Arrays.toString((int[]) null) + " user=" + this.f18356A + ")";
    }

    public C1558c(Context context, com.luutinhit.launcher6.compat.f fVar, com.luutinhit.launcher6.compat.q qVar, X0 x02, boolean z5) {
        this.f17844G = 0;
        this.f17845H = 0;
        this.f17843F = fVar.a();
        this.f17842E = fVar.b();
        this.f18359m = -1L;
        this.f17844G = g(fVar);
        if (w3.j0.t(fVar.a())) {
            this.f17845H |= 4;
        }
        if (z5) {
            this.f17845H |= 8;
        }
        x02.z(this, fVar);
        this.f17839B = h(context, fVar, qVar);
        this.f18356A = qVar;
    }
}
