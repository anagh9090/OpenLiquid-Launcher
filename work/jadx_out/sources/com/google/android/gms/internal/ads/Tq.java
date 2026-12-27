package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Tq implements Hh {

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f10344k = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    public final Context f10345l;

    /* renamed from: m, reason: collision with root package name */
    public final C1482yd f10346m;

    public Tq(Context context, C1482yd c1482yd) {
        this.f10345l = context;
        this.f10346m = c1482yd;
    }

    public final Bundle a() {
        C1482yd c1482yd = this.f10346m;
        Context context = this.f10345l;
        c1482yd.getClass();
        HashSet hashSet = new HashSet();
        synchronized (c1482yd.f15540a) {
            hashSet.addAll(c1482yd.e);
            c1482yd.e.clear();
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("app", c1482yd.f15543d.b(context, c1482yd.f15542c.j()));
        Bundle bundle2 = new Bundle();
        Iterator it = c1482yd.f15544f.iterator();
        if (!it.hasNext()) {
            bundle.putBundle("slots", bundle2);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C1174rd) it2.next()).a());
            }
            bundle.putParcelableArrayList("ads", arrayList);
            b(hashSet);
            return bundle;
        }
        throw AbstractC1854a.m(it);
    }

    public final synchronized void b(HashSet hashSet) {
        this.f10344k.clear();
        this.f10344k.addAll(hashSet);
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final synchronized void z0(B1.A0 a02) {
        if (a02.f289k != 3) {
            this.f10346m.g(this.f10344k);
        }
    }
}
