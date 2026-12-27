package androidx.drawerlayout.widget;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class a implements View.OnApplyWindowInsetsListener {
    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean z5;
        DrawerLayout drawerLayout = (DrawerLayout) view;
        if (windowInsets.getSystemWindowInsetTop() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        drawerLayout.setChildInsets(windowInsets, z5);
        return windowInsets.consumeSystemWindowInsets();
    }
}
