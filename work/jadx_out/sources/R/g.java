package R;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes.dex */
public abstract class g {
    public static void a(NestedScrollView nestedScrollView, float f6) {
        try {
            nestedScrollView.setFrameContentVelocity(f6);
        } catch (LinkageError unused) {
        }
    }
}
