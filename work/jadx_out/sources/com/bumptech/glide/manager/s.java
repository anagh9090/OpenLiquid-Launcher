package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class s implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f6874a;

    public s(w wVar) {
        this.f6874a = wVar;
    }

    @Override // com.bumptech.glide.manager.a
    public final void a(boolean z5) {
        ArrayList arrayList;
        s1.m.a();
        synchronized (this.f6874a) {
            arrayList = new ArrayList((HashSet) this.f6874a.f6886l);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((a) obj).a(z5);
        }
    }
}
