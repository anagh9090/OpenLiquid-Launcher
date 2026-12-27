package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Ht extends Jt {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1103pt f8667p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ht(C1103pt c1103pt, CharSequence charSequence) {
        super(charSequence);
        this.f8667p = c1103pt;
    }

    @Override // com.google.android.gms.internal.ads.Jt
    public final int a(int i6) {
        return i6 + 1;
    }

    @Override // com.google.android.gms.internal.ads.Jt
    public final int b(int i6) {
        CharSequence charSequence = this.f8956m;
        int length = charSequence.length();
        Ct.z(i6, length);
        while (i6 < length) {
            if (charSequence.charAt(i6) == ((C1454xt) this.f8667p.f13715l).f15461k) {
                return i6;
            }
            i6++;
        }
        return -1;
    }
}
