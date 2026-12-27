package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.lf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0913lf {

    /* renamed from: a, reason: collision with root package name */
    public int f12954a;

    /* renamed from: b, reason: collision with root package name */
    public int f12955b;

    /* renamed from: c, reason: collision with root package name */
    public final Iu f12956c;

    /* renamed from: d, reason: collision with root package name */
    public final Iu f12957d;
    public final Iu e;

    /* renamed from: f, reason: collision with root package name */
    public final C0408Ze f12958f;
    public Iu g;

    /* renamed from: h, reason: collision with root package name */
    public int f12959h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f12960i;

    /* renamed from: j, reason: collision with root package name */
    public final HashSet f12961j;

    public C0913lf() {
        this.f12954a = Integer.MAX_VALUE;
        this.f12955b = Integer.MAX_VALUE;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        this.f12956c = iu;
        this.f12957d = iu;
        this.e = iu;
        this.f12958f = C0408Ze.f11207a;
        this.g = iu;
        this.f12959h = 0;
        this.f12960i = new HashMap();
        this.f12961j = new HashSet();
    }

    public C0913lf(C0601eG c0601eG) {
        this.f12954a = c0601eG.f14108a;
        this.f12955b = c0601eG.f14109b;
        this.f12956c = c0601eG.f14110c;
        this.f12957d = c0601eG.f14111d;
        this.e = c0601eG.e;
        this.f12958f = c0601eG.f14112f;
        this.g = c0601eG.g;
        this.f12959h = c0601eG.f14113h;
        this.f12961j = new HashSet(c0601eG.f14115j);
        this.f12960i = new HashMap(c0601eG.f14114i);
    }
}
