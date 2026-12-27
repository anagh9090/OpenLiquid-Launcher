package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import com.luutinhit.launcher6.util.RoundedImageView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18851a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18852b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f18853c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f18854d;
    public final /* synthetic */ int e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18855f;
    public final /* synthetic */ PhotoWidget g;

    public e0(PhotoWidget photoWidget, long j6, int i6, List list, Context context, int i7, String str) {
        this.g = photoWidget;
        this.f18851a = j6;
        this.f18852b = i6;
        this.f18853c = list;
        this.f18854d = context;
        this.e = i7;
        this.f18855f = str;
    }

    public final void a() {
        PhotoWidget photoWidget = this.g;
        long j6 = photoWidget.f18768f1;
        final long j7 = this.f18851a;
        if (j7 == j6) {
            if (this.f18852b + 1 < this.f18853c.size()) {
                final int i6 = this.f18852b;
                final long j8 = this.f18851a;
                final Context context = this.f18854d;
                final int i7 = this.e;
                final List list = this.f18853c;
                photoWidget.post(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        e0 e0Var = e0.this;
                        e0Var.getClass();
                        int i8 = i6 + 1;
                        int i9 = PhotoWidget.f18762k1;
                        e0Var.g.N0(context, i7, list, i8, j8);
                    }
                });
                return;
            }
            if (photoWidget.f18765c1 != null) {
                final Context context2 = this.f18854d;
                photoWidget.post(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PhotoWidget photoWidget2 = e0.this.g;
                        if (j7 == photoWidget2.f18768f1 && photoWidget2.f18765c1 != null) {
                            photoWidget2.O0(context2);
                        }
                    }
                });
            }
        }
    }

    public final void b(Object obj) {
        RoundedImageView roundedImageView;
        PhotoWidget photoWidget = this.g;
        if (this.f18851a == photoWidget.f18768f1 && (roundedImageView = photoWidget.f18765c1) != null) {
            String str = this.f18855f;
            roundedImageView.setTag(str);
            int i6 = this.e;
            if (i6 > 0) {
                f0 c6 = f0.c(this.f18854d);
                if (i6 > 0) {
                    ConcurrentHashMap concurrentHashMap = c6.f18863l;
                    if (str.isEmpty()) {
                        concurrentHashMap.remove(Integer.valueOf(i6));
                    } else {
                        concurrentHashMap.put(Integer.valueOf(i6), str);
                    }
                }
            }
        }
    }
}
