package com.google.android.gms.internal.ads;

import O.C0083p;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class I3 implements Comparable {

    /* renamed from: k, reason: collision with root package name */
    public final M3 f8691k;

    /* renamed from: l, reason: collision with root package name */
    public final int f8692l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8693m;

    /* renamed from: n, reason: collision with root package name */
    public final int f8694n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8695o;

    /* renamed from: p, reason: collision with root package name */
    public final J3 f8696p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f8697q;

    /* renamed from: r, reason: collision with root package name */
    public B1.B0 f8698r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f8699s;

    /* renamed from: t, reason: collision with root package name */
    public C1421x3 f8700t;

    /* renamed from: u, reason: collision with root package name */
    public androidx.work.impl.constraints.trackers.h f8701u;

    /* renamed from: v, reason: collision with root package name */
    public final C0083p f8702v;

    /* JADX WARN: Type inference failed for: r3v1, types: [O.p, java.lang.Object] */
    public I3(int i6, String str, J3 j32) {
        M3 m32;
        Uri parse;
        String host;
        if (M3.f9278c) {
            m32 = new M3();
        } else {
            m32 = null;
        }
        this.f8691k = m32;
        this.f8695o = new Object();
        int i7 = 0;
        this.f8699s = false;
        this.f8700t = null;
        this.f8692l = i6;
        this.f8693m = str;
        this.f8696p = j32;
        ?? obj = new Object();
        obj.f2280a = 2500;
        this.f8702v = obj;
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            i7 = host.hashCode();
        }
        this.f8694n = i7;
    }

    public abstract V0.b a(G3 g32);

    public final String b() {
        int i6 = this.f8692l;
        String str = this.f8693m;
        if (i6 != 0) {
            return Up.o(Integer.toString(1), "-", str);
        }
        return str;
    }

    public Map c() {
        return Collections.EMPTY_MAP;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f8697q.intValue() - ((I3) obj).f8697q.intValue();
    }

    public final void d(String str) {
        if (M3.f9278c) {
            this.f8691k.a(str, Thread.currentThread().getId());
        }
    }

    public abstract void e(Object obj);

    public final void f(String str) {
        B1.B0 b02 = this.f8698r;
        if (b02 != null) {
            synchronized (((HashSet) b02.f295b)) {
                ((HashSet) b02.f295b).remove(this);
            }
            synchronized (((ArrayList) b02.f300i)) {
                Iterator it = ((ArrayList) b02.f300i).iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
            b02.c();
        }
        if (M3.f9278c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0978n(this, str, id));
            } else {
                this.f8691k.a(str, id);
                this.f8691k.b(toString());
            }
        }
    }

    public final void g() {
        androidx.work.impl.constraints.trackers.h hVar;
        synchronized (this.f8695o) {
            hVar = this.f8701u;
        }
        if (hVar != null) {
            hVar.t(this);
        }
    }

    public final void h(V0.b bVar) {
        androidx.work.impl.constraints.trackers.h hVar;
        synchronized (this.f8695o) {
            hVar = this.f8701u;
        }
        if (hVar != null) {
            hVar.v(this, bVar);
        }
    }

    public final void i() {
        B1.B0 b02 = this.f8698r;
        if (b02 != null) {
            b02.c();
        }
    }

    public final void j(androidx.work.impl.constraints.trackers.h hVar) {
        synchronized (this.f8695o) {
            this.f8701u = hVar;
        }
    }

    public final boolean k() {
        boolean z5;
        synchronized (this.f8695o) {
            z5 = this.f8699s;
        }
        return z5;
    }

    public final void l() {
        synchronized (this.f8695o) {
        }
    }

    public byte[] m() {
        return null;
    }

    public final String toString() {
        String valueOf = String.valueOf(Integer.toHexString(this.f8694n));
        l();
        return "[ ] " + this.f8693m + " " + "0x".concat(valueOf) + " NORMAL " + this.f8697q;
    }
}
