package B0;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class z extends y {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f288i = true;

    @Override // com.bumptech.glide.e
    public void T(int i6, View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.T(i6, view);
        } else if (f288i) {
            try {
                view.setTransitionVisibility(i6);
            } catch (NoSuchMethodError unused) {
                f288i = false;
            }
        }
    }
}
