package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.p5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1072p5 {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f13510a;

    /* renamed from: b, reason: collision with root package name */
    public final List f13511b;

    /* renamed from: c, reason: collision with root package name */
    public final Iu f13512c;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public C1072p5(Uri uri, Iu iu) {
        List list = Collections.EMPTY_LIST;
        this.f13510a = uri;
        ArrayList arrayList = AbstractC0734ha.f12365a;
        this.f13511b = list;
        this.f13512c = iu;
        Object[] objArr = new Object[4];
        if (iu.f8797n <= 0) {
            AbstractC1191ru.l(0, objArr);
        } else {
            iu.get(0);
            throw new ClassCastException();
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1072p5) {
                C1072p5 c1072p5 = (C1072p5) obj;
                if (this.f13510a.equals(c1072p5.f13510a)) {
                    int i6 = AbstractC1230sp.f14158a;
                    if (this.f13511b.equals(c1072p5.f13511b) && this.f13512c.equals(c1072p5.f13512c)) {
                        Object obj2 = -9223372036854775807L;
                        if (obj2.equals(obj2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (int) ((((this.f13512c.hashCode() + ((this.f13511b.hashCode() + (this.f13510a.hashCode() * 923521)) * 961)) * 31) * 31) - Long.MAX_VALUE);
    }
}
