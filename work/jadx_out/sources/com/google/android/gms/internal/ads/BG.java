package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class BG {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7301a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7302b;

    /* renamed from: c, reason: collision with root package name */
    public A0 f7303c;

    /* renamed from: d, reason: collision with root package name */
    public long f7304d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public long f7305f;
    public final C1110q g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorC1478yG f7306h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CG f7307i;

    public BG(CG cg, Context context) {
        this.f7307i = cg;
        this.f7301a = context;
        AbstractC1230sp.e(context);
        this.f7302b = new ArrayList();
        this.f7304d = -9223372036854775807L;
        this.g = C1110q.f13725l;
        this.f7306h = CG.f7462m;
    }

    public final void a() {
        this.e = false;
        this.f7304d = -9223372036854775807L;
        CG cg = this.f7307i;
        if (cg.f7472l == 1) {
            cg.f7471k++;
            cg.f7465c.g();
            C0530cp c0530cp = cg.f7469i;
            K.w(c0530cp);
            c0530cp.b(new RunnableC0746hm(21, cg));
        }
    }

    public final void b(long j6, long j7) {
        try {
            this.f7307i.b(j6, j7);
        } catch (PC e) {
            A0 a02 = this.f7303c;
            if (a02 == null) {
                a02 = new A0(new S());
            }
            throw new C1197s(e, a02);
        }
    }

    public final void c() {
        boolean z5;
        if (this.f7303c == null) {
            return;
        }
        new ArrayList().addAll(this.f7302b);
        A0 a02 = this.f7303c;
        a02.getClass();
        K.w(null);
        PD pd = a02.f7142y;
        if (pd == null || !pd.c()) {
            PD pd2 = PD.f9703h;
        }
        StringBuilder sb = new StringBuilder("width must be positive, but is: ");
        int i6 = a02.f7135r;
        sb.append(i6);
        String sb2 = sb.toString();
        boolean z6 = false;
        if (i6 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.S(sb2, z5);
        StringBuilder sb3 = new StringBuilder("height must be positive, but is: ");
        int i7 = a02.f7136s;
        sb3.append(i7);
        String sb4 = sb3.toString();
        if (i7 > 0) {
            z6 = true;
        }
        K.S(sb4, z6);
        throw null;
    }
}
