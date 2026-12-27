package S2;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public Drawable f3063a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f3064b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f3065c;

    /* renamed from: d, reason: collision with root package name */
    public int f3066d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public TabLayout f3067f;
    public k g;

    public final void a() {
        TabLayout tabLayout = this.f3067f;
        if (tabLayout != null) {
            tabLayout.j(this, true);
            return;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
}
