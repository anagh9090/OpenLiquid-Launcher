package com.luutinhit.launcher6.leftpage.database;

import I4.d;
import K0.l;
import V0.b;
import android.content.Context;
import com.google.android.gms.ads.internal.util.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import q3.C2030b;
import s0.C2100b;
import s0.C2107i;
import w0.InterfaceC2175b;

/* loaded from: classes.dex */
public final class LeftPageWidgetDatabase_Impl extends LeftPageWidgetDatabase {

    /* renamed from: l, reason: collision with root package name */
    public volatile C2030b f18462l;

    @Override // s0.m
    public final C2107i d() {
        return new C2107i(this, new HashMap(0), new HashMap(0), "LeftPageWidget");
    }

    @Override // s0.m
    public final InterfaceC2175b e(C2100b c2100b) {
        p pVar = new p(c2100b, new l(this), "fc241614abab42898ea133b50fc265df", "cb688170a96a1e58a794aa9c0a7d4fac");
        Context context = c2100b.f23912a;
        d.e(context, "context");
        return c2100b.f23914c.j(new b(context, c2100b.f23913b, pVar, false));
    }

    @Override // s0.m
    public final List f(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // s0.m
    public final Set h() {
        return new HashSet();
    }

    @Override // s0.m
    public final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put(C2030b.class, Collections.EMPTY_LIST);
        return hashMap;
    }

    @Override // com.luutinhit.launcher6.leftpage.database.LeftPageWidgetDatabase
    public final C2030b o() {
        C2030b c2030b;
        if (this.f18462l != null) {
            return this.f18462l;
        }
        synchronized (this) {
            try {
                if (this.f18462l == null) {
                    this.f18462l = new C2030b(this);
                }
                c2030b = this.f18462l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2030b;
    }
}
