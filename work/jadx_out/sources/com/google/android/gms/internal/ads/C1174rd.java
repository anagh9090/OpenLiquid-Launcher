package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.google.android.gms.internal.ads.rd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1174rd {

    /* renamed from: a, reason: collision with root package name */
    public final C0162a f13959a;

    /* renamed from: b, reason: collision with root package name */
    public final C1482yd f13960b;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13963f;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13962d = new Object();
    public long g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f13964h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f13965i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f13966j = -1;

    /* renamed from: k, reason: collision with root package name */
    public long f13967k = -1;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f13961c = new LinkedList();

    public C1174rd(C0162a c0162a, C1482yd c1482yd, String str, String str2) {
        this.f13959a = c0162a;
        this.f13960b = c1482yd;
        this.e = str;
        this.f13963f = str2;
    }

    public final Bundle a() {
        Bundle bundle;
        synchronized (this.f13962d) {
            try {
                bundle = new Bundle();
                bundle.putString("seq_num", this.e);
                bundle.putString("slotid", this.f13963f);
                bundle.putBoolean("ismediation", false);
                bundle.putLong("treq", this.f13966j);
                bundle.putLong("tresponse", this.f13967k);
                bundle.putLong("timp", this.g);
                bundle.putLong("tload", this.f13964h);
                bundle.putLong("pcc", this.f13965i);
                bundle.putLong("tfetch", -1L);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it = this.f13961c.iterator();
                while (it.hasNext()) {
                    C1131qd c1131qd = (C1131qd) it.next();
                    c1131qd.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("topen", c1131qd.f13833a);
                    bundle2.putLong("tclose", c1131qd.f13834b);
                    arrayList.add(bundle2);
                }
                bundle.putParcelableArrayList("tclick", arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }
}
