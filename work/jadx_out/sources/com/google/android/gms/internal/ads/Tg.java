package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
public final class Tg implements Ug {

    /* renamed from: a, reason: collision with root package name */
    public final Map f10322a;

    public Tg(Map map) {
        this.f10322a = map;
    }

    @Override // com.google.android.gms.internal.ads.Ug
    public final InterfaceC0615en a(int i6, String str) {
        return (InterfaceC0615en) this.f10322a.get(str);
    }
}
