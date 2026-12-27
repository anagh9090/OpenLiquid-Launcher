package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class Jt implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public String f8954k;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f8956m;

    /* renamed from: l, reason: collision with root package name */
    public int f8955l = 2;

    /* renamed from: n, reason: collision with root package name */
    public int f8957n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f8958o = Integer.MAX_VALUE;

    public Jt(CharSequence charSequence) {
        this.f8956m = charSequence;
    }

    public abstract int a(int i6);

    public abstract int b(int i6);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int a6;
        int i6 = this.f8955l;
        if (i6 != 4) {
            int i7 = i6 - 1;
            String str = null;
            if (i6 != 0) {
                if (i7 == 0) {
                    return true;
                }
                if (i7 != 2) {
                    this.f8955l = 4;
                    int i8 = this.f8957n;
                    while (true) {
                        int i9 = this.f8957n;
                        if (i9 != -1) {
                            int b2 = b(i9);
                            CharSequence charSequence = this.f8956m;
                            if (b2 == -1) {
                                b2 = charSequence.length();
                                this.f8957n = -1;
                                a6 = -1;
                            } else {
                                a6 = a(b2);
                                this.f8957n = a6;
                            }
                            if (a6 == i8) {
                                int i10 = a6 + 1;
                                this.f8957n = i10;
                                if (i10 > charSequence.length()) {
                                    this.f8957n = -1;
                                }
                            } else {
                                if (i8 < b2) {
                                    charSequence.charAt(i8);
                                }
                                if (i8 < b2) {
                                    charSequence.charAt(b2 - 1);
                                }
                                int i11 = this.f8958o;
                                if (i11 == 1) {
                                    b2 = charSequence.length();
                                    this.f8957n = -1;
                                    if (b2 > i8) {
                                        charSequence.charAt(b2 - 1);
                                    }
                                } else {
                                    this.f8958o = i11 - 1;
                                }
                                str = charSequence.subSequence(i8, b2).toString();
                            }
                        } else {
                            this.f8955l = 3;
                            break;
                        }
                    }
                    this.f8954k = str;
                    if (this.f8955l != 3) {
                        this.f8955l = 1;
                        return true;
                    }
                }
                return false;
            }
            throw null;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f8955l = 2;
            String str = this.f8954k;
            this.f8954k = null;
            return str;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
