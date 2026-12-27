package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import x1.C2231a;

/* loaded from: classes.dex */
public final class Hq {

    /* renamed from: a, reason: collision with root package name */
    public B1.V0 f8645a;

    /* renamed from: b, reason: collision with root package name */
    public B1.Y0 f8646b;

    /* renamed from: c, reason: collision with root package name */
    public String f8647c;

    /* renamed from: d, reason: collision with root package name */
    public B1.S0 f8648d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f8649f;
    public ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public C1119q8 f8650h;

    /* renamed from: i, reason: collision with root package name */
    public B1.b1 f8651i;

    /* renamed from: j, reason: collision with root package name */
    public C2231a f8652j;

    /* renamed from: k, reason: collision with root package name */
    public x1.d f8653k;

    /* renamed from: l, reason: collision with root package name */
    public B1.O f8654l;

    /* renamed from: m, reason: collision with root package name */
    public int f8655m = 1;

    /* renamed from: n, reason: collision with root package name */
    public L9 f8656n;

    /* renamed from: o, reason: collision with root package name */
    public final J0.n f8657o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8658p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8659q;

    /* renamed from: r, reason: collision with root package name */
    public Ao f8660r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f8661s;

    /* renamed from: t, reason: collision with root package name */
    public Bundle f8662t;

    /* renamed from: u, reason: collision with root package name */
    public B1.S f8663u;

    public Hq() {
        J0.n nVar = new J0.n();
        nVar.f1772l = 2;
        this.f8657o = nVar;
        this.f8658p = false;
        this.f8659q = false;
        this.f8661s = false;
    }

    public final Iq a() {
        W1.w.f(this.f8647c, "ad unit must not be null");
        W1.w.f(this.f8646b, "ad size must not be null");
        W1.w.f(this.f8645a, "ad request must not be null");
        return new Iq(this);
    }
}
