package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class Y9 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11025k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V9 f11026l;

    public /* synthetic */ Y9(V9 v9, int i6) {
        this.f11025k = i6;
        this.f11026l = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11025k) {
            case 0:
                this.f11026l.f10526k.destroy();
                return;
            case 1:
                this.f11026l.f10526k.destroy();
                return;
            default:
                C0812j9 c0812j9 = AbstractC0900l9.f12904o;
                V9 v9 = this.f11026l;
                v9.f("/result", c0812j9);
                v9.f10526k.destroy();
                return;
        }
    }
}
