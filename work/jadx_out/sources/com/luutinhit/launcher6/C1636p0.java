package com.luutinhit.launcher6;

/* renamed from: com.luutinhit.launcher6.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1636p0 {

    /* renamed from: i, reason: collision with root package name */
    public boolean f19060i;

    /* renamed from: m, reason: collision with root package name */
    public I2.D f19064m;

    /* renamed from: a, reason: collision with root package name */
    public int f19054a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f19055b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f19056c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f19057d = -1;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public C1632o0 f19058f = null;
    public Object g = null;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1624m0 f19059h = null;

    /* renamed from: j, reason: collision with root package name */
    public n3 f19061j = null;

    /* renamed from: k, reason: collision with root package name */
    public boolean f19062k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f19063l = true;

    public final float[] a(float[] fArr) {
        if (fArr == null) {
            fArr = new float[2];
        }
        int i6 = this.f19054a - this.f19056c;
        int i7 = this.f19055b - this.f19057d;
        fArr[0] = (this.f19058f.getDragRegion().width() / 2) + i6;
        fArr[1] = (this.f19058f.getDragRegion().height() / 2) + i7;
        return fArr;
    }
}
