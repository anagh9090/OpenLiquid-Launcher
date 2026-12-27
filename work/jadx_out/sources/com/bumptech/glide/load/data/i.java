package com.bumptech.glide.load.data;

import a1.C0156f;
import android.os.ParcelFileDescriptor;
import g1.w;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i implements g {

    /* renamed from: m, reason: collision with root package name */
    public static final h f6829m = new h(0);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6830k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f6831l;

    public i() {
        this.f6830k = 0;
        this.f6831l = new HashMap();
    }

    @Override // com.bumptech.glide.load.data.g
    public Object a() {
        switch (this.f6830k) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f6831l).rewind();
            case 2:
                return this.f6831l;
            default:
                w wVar = (w) this.f6831l;
                wVar.reset();
                return wVar;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public void b() {
        switch (this.f6830k) {
            case 1:
            case 2:
                return;
            default:
                ((w) this.f6831l).c();
                return;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f6831l).rewind();
    }

    public i(InputStream inputStream, C0156f c0156f) {
        this.f6830k = 3;
        w wVar = new w(inputStream, c0156f);
        this.f6831l = wVar;
        wVar.mark(5242880);
    }

    public i(ParcelFileDescriptor parcelFileDescriptor) {
        this.f6830k = 1;
        this.f6831l = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public i(Object obj) {
        this.f6830k = 2;
        this.f6831l = obj;
    }

    private final void c() {
    }

    private final void d() {
    }
}
