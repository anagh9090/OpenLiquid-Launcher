package T2;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f3255a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f3256b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f3257c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3258d;

    public q(TextInputLayout textInputLayout, int i6) {
        this.f3255a = textInputLayout;
        this.f3256b = textInputLayout.getContext();
        this.f3257c = textInputLayout.getEndIconView();
        this.f3258d = i6;
    }

    public abstract void a();

    public boolean b(int i6) {
        return true;
    }

    public void c(boolean z5) {
    }
}
