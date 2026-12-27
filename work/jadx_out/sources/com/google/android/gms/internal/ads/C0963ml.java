package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.ml, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0963ml implements InterfaceC1232sr {

    /* renamed from: l, reason: collision with root package name */
    public final C0788il f13160l;

    /* renamed from: m, reason: collision with root package name */
    public final C0162a f13161m;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f13159k = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f13162n = new HashMap();

    public C0963ml(C0788il c0788il, Set set, C0162a c0162a) {
        this.f13160l = c0788il;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0919ll c0919ll = (C0919ll) it.next();
            HashMap hashMap = this.f13162n;
            c0919ll.getClass();
            hashMap.put(EnumC1057or.f13459o, c0919ll);
        }
        this.f13161m = c0162a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void H(EnumC1057or enumC1057or, String str, Throwable th) {
        HashMap hashMap = this.f13159k;
        if (hashMap.containsKey(enumC1057or)) {
            this.f13161m.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - ((Long) hashMap.get(enumC1057or)).longValue();
            String valueOf = String.valueOf(str);
            this.f13160l.f12534a.put("task.".concat(valueOf), "f.".concat(String.valueOf(Long.toString(elapsedRealtime))));
        }
        if (this.f13162n.containsKey(enumC1057or)) {
            a(enumC1057or, false);
        }
    }

    public final void a(EnumC1057or enumC1057or, boolean z5) {
        String str;
        HashMap hashMap = this.f13162n;
        EnumC1057or enumC1057or2 = ((C0919ll) hashMap.get(enumC1057or)).f13018b;
        HashMap hashMap2 = this.f13159k;
        if (hashMap2.containsKey(enumC1057or2)) {
            if (true != z5) {
                str = "f.";
            } else {
                str = "s.";
            }
            this.f13161m.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - ((Long) hashMap2.get(enumC1057or2)).longValue();
            this.f13160l.f12534a.put("label.".concat(((C0919ll) hashMap.get(enumC1057or)).f13017a), str.concat(String.valueOf(Long.toString(elapsedRealtime))));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void p(EnumC1057or enumC1057or, String str) {
        this.f13161m.getClass();
        this.f13159k.put(enumC1057or, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void w(EnumC1057or enumC1057or, String str) {
        HashMap hashMap = this.f13159k;
        if (hashMap.containsKey(enumC1057or)) {
            this.f13161m.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - ((Long) hashMap.get(enumC1057or)).longValue();
            String valueOf = String.valueOf(str);
            this.f13160l.f12534a.put("task.".concat(valueOf), "s.".concat(String.valueOf(Long.toString(elapsedRealtime))));
        }
        if (this.f13162n.containsKey(enumC1057or)) {
            a(enumC1057or, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void e(String str) {
    }
}
