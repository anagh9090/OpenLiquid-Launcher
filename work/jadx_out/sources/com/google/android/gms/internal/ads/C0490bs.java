package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.bs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0490bs {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f11525b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11526a = new ArrayList();

    public final void a(View view, Rr rr) {
        C0446as c0446as;
        if (view != null) {
            if (f11525b.matcher("Ad overlay").matches()) {
                ArrayList arrayList = this.f11526a;
                int size = arrayList.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        c0446as = (C0446as) obj;
                        if (c0446as.f11366a.get() == view) {
                            break;
                        }
                    } else {
                        c0446as = null;
                        break;
                    }
                }
                if (c0446as == null) {
                    arrayList.add(new C0446as(view, rr));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
        }
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }
}
