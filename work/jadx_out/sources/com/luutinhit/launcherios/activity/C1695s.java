package com.luutinhit.launcherios.activity;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.luutinhit.launcher6.f3;
import q1.InterfaceC2024c;

/* renamed from: com.luutinhit.launcherios.activity.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1695s extends p1.b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ IconChangeActivity f20082n;

    public C1695s(IconChangeActivity iconChangeActivity) {
        this.f20082n = iconChangeActivity;
    }

    @Override // p1.f
    public final void e(Object obj, InterfaceC2024c interfaceC2024c) {
        Bitmap bitmap = (Bitmap) obj;
        IconChangeActivity iconChangeActivity = this.f20082n;
        try {
            bitmap.getWidth();
            bitmap.getHeight();
            Bitmap t5 = f3.t(iconChangeActivity.f19778K, bitmap);
            if (t5 != null && iconChangeActivity.f19783P > 0 && (t5.getWidth() != iconChangeActivity.f19783P || t5.getHeight() != iconChangeActivity.f19783P)) {
                int i6 = iconChangeActivity.f19783P;
                t5 = Bitmap.createScaledBitmap(t5, i6, i6, true);
            }
            int i7 = iconChangeActivity.f19785R;
            if (i7 != -1) {
                iconChangeActivity.f19781N.t(t5, i7);
                iconChangeActivity.F();
            } else {
                AppCompatImageView appCompatImageView = iconChangeActivity.f19784Q;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageBitmap(t5);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // p1.f
    public final void j(Drawable drawable) {
    }
}
