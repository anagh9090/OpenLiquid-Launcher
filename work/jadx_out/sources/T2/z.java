package T2;

import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3300k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f3301l;

    public /* synthetic */ z(TextInputLayout textInputLayout, int i6) {
        this.f3300k = i6;
        this.f3301l = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3300k) {
            case 0:
                TextInputLayout textInputLayout = this.f3301l;
                textInputLayout.f16404o0.performClick();
                textInputLayout.f16404o0.jumpDrawablesToCurrentState();
                return;
            default:
                this.f3301l.f16403o.requestLayout();
                return;
        }
    }
}
