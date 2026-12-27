package B0;

import android.view.View;

/* loaded from: classes.dex */
public class y extends x {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f287h = true;

    @Override // com.bumptech.glide.e
    public void S(View view, int i6, int i7, int i8, int i9) {
        if (f287h) {
            try {
                view.setLeftTopRightBottom(i6, i7, i8, i9);
            } catch (NoSuchMethodError unused) {
                f287h = false;
            }
        }
    }
}
