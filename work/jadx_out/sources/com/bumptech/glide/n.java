package com.bumptech.glide;

import com.bumptech.glide.manager.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class n implements com.bumptech.glide.manager.a {

    /* renamed from: a, reason: collision with root package name */
    public final w f6890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6891b;

    public n(o oVar, w wVar) {
        this.f6891b = oVar;
        this.f6890a = wVar;
    }

    @Override // com.bumptech.glide.manager.a
    public final void a(boolean z5) {
        if (z5) {
            synchronized (this.f6891b) {
                w wVar = this.f6890a;
                ArrayList e = s1.m.e((Set) wVar.f6888n);
                int size = e.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = e.get(i6);
                    i6++;
                    o1.c cVar = (o1.c) obj;
                    if (!cVar.j() && !cVar.c()) {
                        cVar.clear();
                        if (!wVar.f6887m) {
                            cVar.g();
                        } else {
                            ((HashSet) wVar.f6886l).add(cVar);
                        }
                    }
                }
            }
        }
    }
}
