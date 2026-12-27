package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import java.util.Arrays;

/* renamed from: com.luutinhit.launcher6.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1584i1 {

    /* renamed from: l, reason: collision with root package name */
    public int f18358l;

    /* renamed from: v, reason: collision with root package name */
    public int f18368v;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f18371y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f18372z;

    /* renamed from: k, reason: collision with root package name */
    public long f18357k = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f18359m = -1;

    /* renamed from: n, reason: collision with root package name */
    public long f18360n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f18361o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f18362p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f18363q = 1;

    /* renamed from: r, reason: collision with root package name */
    public int f18364r = 1;

    /* renamed from: s, reason: collision with root package name */
    public int f18365s = 1;

    /* renamed from: t, reason: collision with root package name */
    public int f18366t = 1;

    /* renamed from: u, reason: collision with root package name */
    public int f18367u = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f18369w = 0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18370x = false;

    /* renamed from: A, reason: collision with root package name */
    public com.luutinhit.launcher6.compat.q f18356A = com.luutinhit.launcher6.compat.q.b();

    public final void a(AbstractC1584i1 abstractC1584i1) {
        this.f18357k = abstractC1584i1.f18357k;
        this.f18361o = abstractC1584i1.f18361o;
        this.f18362p = abstractC1584i1.f18362p;
        this.f18363q = abstractC1584i1.f18363q;
        this.f18364r = abstractC1584i1.f18364r;
        this.f18367u = abstractC1584i1.f18367u;
        this.f18360n = abstractC1584i1.f18360n;
        this.f18358l = abstractC1584i1.f18358l;
        this.f18359m = abstractC1584i1.f18359m;
        this.f18356A = abstractC1584i1.f18356A;
        this.f18372z = abstractC1584i1.f18372z;
    }

    public Intent b() {
        throw new RuntimeException("Unexpected Intent");
    }

    public boolean c() {
        return false;
    }

    public void d(Context context, ContentValues contentValues) {
        contentValues.put("itemType", Integer.valueOf(this.f18358l));
        contentValues.put("container", Long.valueOf(this.f18359m));
        contentValues.put("screen", Long.valueOf(this.f18360n));
        contentValues.put("cellX", Integer.valueOf(this.f18361o));
        contentValues.put("cellY", Integer.valueOf(this.f18362p));
        contentValues.put("spanX", Integer.valueOf(this.f18363q));
        contentValues.put("spanY", Integer.valueOf(this.f18364r));
        contentValues.put("rank", Integer.valueOf(this.f18367u));
        contentValues.put("profileId", Long.valueOf(com.luutinhit.launcher6.compat.r.e(context).f(this.f18356A)));
        if (this.f18360n != -201) {
        } else {
            throw new RuntimeException("Screen id should not be EXTRA_EMPTY_SCREEN_ID");
        }
    }

    public void e() {
    }

    public String toString() {
        return "Item(id=" + this.f18357k + " type=" + this.f18358l + " container=" + this.f18359m + " screen=" + this.f18360n + " cellX=" + this.f18361o + " cellY=" + this.f18362p + " spanX=" + this.f18363q + " spanY=" + this.f18364r + " dropPos=" + Arrays.toString((int[]) null) + " user=" + this.f18356A + ")";
    }
}
