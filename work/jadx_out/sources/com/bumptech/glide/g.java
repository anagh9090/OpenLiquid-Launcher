package com.bumptech.glide;

import a1.C0156f;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import r.C2039e;

/* loaded from: classes.dex */
public final class g extends ContextWrapper {

    /* renamed from: k, reason: collision with root package name */
    public static final a f6781k = new p();

    /* renamed from: a, reason: collision with root package name */
    public final C0156f f6782a;

    /* renamed from: b, reason: collision with root package name */
    public final Z0.l f6783b;

    /* renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.manager.e f6784c;

    /* renamed from: d, reason: collision with root package name */
    public final b f6785d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final C2039e f6786f;
    public final Z0.m g;

    /* renamed from: h, reason: collision with root package name */
    public final I0.j f6787h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6788i;

    /* renamed from: j, reason: collision with root package name */
    public o1.e f6789j;

    public g(Context context, C0156f c0156f, V0.b bVar, com.bumptech.glide.manager.e eVar, b bVar2, C2039e c2039e, List list, Z0.m mVar, I0.j jVar, int i6) {
        super(context.getApplicationContext());
        this.f6782a = c0156f;
        this.f6784c = eVar;
        this.f6785d = bVar2;
        this.e = list;
        this.f6786f = c2039e;
        this.g = mVar;
        this.f6787h = jVar;
        this.f6788i = i6;
        this.f6783b = new Z0.l(bVar);
    }

    public final synchronized o1.e a() {
        try {
            if (this.f6789j == null) {
                this.f6789j = (o1.e) this.f6785d.b().s();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6789j;
    }

    public final j b() {
        return (j) this.f6783b.get();
    }
}
