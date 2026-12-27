package com.luutinhit.launcher6;

import android.view.View;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final View f17064a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17065b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17066c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17067d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final long f17068f;
    public final long g;

    public J(View view, AbstractC1584i1 abstractC1584i1) {
        this.f17065b = -1;
        this.f17066c = -1;
        this.f17064a = view;
        this.f17065b = abstractC1584i1.f18361o;
        this.f17066c = abstractC1584i1.f18362p;
        this.f17067d = abstractC1584i1.f18363q;
        this.e = abstractC1584i1.f18364r;
        this.f17068f = abstractC1584i1.f18360n;
        this.g = abstractC1584i1.f18359m;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Cell[view=");
        View view = this.f17064a;
        if (view == null) {
            obj = "null";
        } else {
            obj = view.getClass();
        }
        sb.append(obj);
        sb.append(", x=");
        sb.append(this.f17065b);
        sb.append(", y=");
        return Up.p(sb, this.f17066c, "]");
    }
}
