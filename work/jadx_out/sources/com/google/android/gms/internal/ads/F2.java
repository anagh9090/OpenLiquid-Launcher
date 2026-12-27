package com.google.android.gms.internal.ads;

import android.text.Layout;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class F2 {

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f7954c;

    /* renamed from: a, reason: collision with root package name */
    public long f7952a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f7953b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f7955d = 2;
    public float e = -3.4028235E38f;

    /* renamed from: f, reason: collision with root package name */
    public int f7956f = 1;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public float f7957h = -3.4028235E38f;

    /* renamed from: i, reason: collision with root package name */
    public int f7958i = Integer.MIN_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public float f7959j = 1.0f;

    /* renamed from: k, reason: collision with root package name */
    public int f7960k = Integer.MIN_VALUE;

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0070, code lost:
    
        if (r4 == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0567di a() {
        Layout.Alignment alignment;
        float f6;
        CharSequence charSequence;
        float f7 = this.f7957h;
        float f8 = -3.4028235E38f;
        if (f7 == -3.4028235E38f) {
            int i6 = this.f7955d;
            if (i6 != 4) {
                if (i6 != 5) {
                    f7 = 0.5f;
                } else {
                    f7 = 1.0f;
                }
            } else {
                f7 = 0.0f;
            }
        }
        int i7 = this.f7958i;
        if (i7 == Integer.MIN_VALUE) {
            int i8 = this.f7955d;
            if (i8 != 1) {
                if (i8 != 3) {
                    if (i8 != 4) {
                        if (i8 != 5) {
                            i7 = 1;
                        }
                    }
                }
                i7 = 2;
            }
            i7 = 0;
        }
        C0567di c0567di = new C0567di();
        int i9 = this.f7955d;
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        if (i9 != 5) {
                            AbstractC1854a.t("Unknown textAlignment: ", i9);
                            alignment = null;
                        }
                    }
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            c0567di.f11876c = alignment;
            f6 = this.e;
            int i10 = this.f7956f;
            if (f6 != -3.4028235E38f || i10 != 0 || (f6 >= 0.0f && f6 <= 1.0f)) {
                if (f6 == -3.4028235E38f) {
                    f8 = f6;
                }
                c0567di.e = f8;
                c0567di.f11878f = i10;
                c0567di.g = this.g;
                c0567di.f11879h = f7;
                c0567di.f11880i = i7;
                float f9 = this.f7959j;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException(String.valueOf(i7));
                        }
                    } else if (f7 <= 0.5f) {
                        f7 += f7;
                    } else {
                        float f10 = 1.0f - f7;
                        f7 = f10 + f10;
                    }
                } else {
                    f7 = 1.0f - f7;
                }
                c0567di.f11883l = Math.min(f9, f7);
                c0567di.f11885n = this.f7960k;
                charSequence = this.f7954c;
                if (charSequence != null) {
                    c0567di.f11874a = charSequence;
                }
                return c0567di;
            }
            f8 = 1.0f;
            c0567di.e = f8;
            c0567di.f11878f = i10;
            c0567di.g = this.g;
            c0567di.f11879h = f7;
            c0567di.f11880i = i7;
            float f92 = this.f7959j;
            if (i7 != 0) {
            }
            c0567di.f11883l = Math.min(f92, f7);
            c0567di.f11885n = this.f7960k;
            charSequence = this.f7954c;
            if (charSequence != null) {
            }
            return c0567di;
        }
        alignment = Layout.Alignment.ALIGN_NORMAL;
        c0567di.f11876c = alignment;
        f6 = this.e;
        int i102 = this.f7956f;
        if (f6 != -3.4028235E38f) {
        }
        if (f6 == -3.4028235E38f) {
        }
        c0567di.e = f8;
        c0567di.f11878f = i102;
        c0567di.g = this.g;
        c0567di.f11879h = f7;
        c0567di.f11880i = i7;
        float f922 = this.f7959j;
        if (i7 != 0) {
        }
        c0567di.f11883l = Math.min(f922, f7);
        c0567di.f11885n = this.f7960k;
        charSequence = this.f7954c;
        if (charSequence != null) {
        }
        return c0567di;
    }
}
