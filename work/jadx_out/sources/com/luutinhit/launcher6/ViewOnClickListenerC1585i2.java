package com.luutinhit.launcher6;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;

/* renamed from: com.luutinhit.launcher6.i2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1585i2 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f18373k;

    /* renamed from: l, reason: collision with root package name */
    public final LayoutInflater f18374l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f18375m;

    public ViewOnClickListenerC1585i2(Launcher launcher) {
        this.f18373k = launcher;
        this.f18374l = LayoutInflater.from(launcher);
    }

    public final void a(View view, RunnableC1562d runnableC1562d, String str) {
        if (view != null && view.getVisibility() != 8) {
            view.animate().withLayer().alpha(0.0f).setDuration(200).withEndAction(new F1.c(this, view, str, runnableC1562d, 9, false));
        }
    }

    public final void b(boolean z5) {
        int i6;
        this.f18375m = true;
        Launcher launcher = this.f18373k;
        ViewGroup viewGroup = (ViewGroup) launcher.findViewById(R.id.launcher);
        LayoutInflater layoutInflater = this.f18374l;
        View inflate = layoutInflater.inflate(R.layout.longpress_cling, viewGroup, false);
        inflate.setOnLongClickListener(new ViewOnLongClickListenerC1577g2(this));
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(R.id.cling_content);
        if (z5) {
            i6 = R.layout.longpress_cling_welcome_content;
        } else {
            i6 = R.layout.longpress_cling_content;
        }
        layoutInflater.inflate(i6, viewGroup2);
        viewGroup2.findViewById(R.id.cling_dismiss_longpress_info).setOnClickListener(this);
        if ("crop_bg_top_and_sides".equals(viewGroup2.getTag())) {
            Resources resources = launcher.getResources();
            Resources.Theme theme = launcher.getTheme();
            ThreadLocal threadLocal = G.n.f1239a;
            viewGroup2.setBackground(new D(resources.getDrawable(R.drawable.cling_background, theme)));
        }
        viewGroup.addView(inflate);
        if (z5) {
            return;
        }
        viewGroup2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1581h2(viewGroup2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i6 = 1;
        int i7 = 0;
        Launcher launcher = this.f18373k;
        int id = view.getId();
        if (id == R.id.cling_dismiss_migration_use_default) {
            launcher.showWorkspaceSearchAndHotseat();
            launcher.getWorkspace().post(new RunnableC1573f2(this, i7));
            return;
        }
        if (id == R.id.cling_dismiss_migration_copy_apps) {
            LauncherModel model = launcher.getModel();
            model.y(false);
            model.C(-1001, 3);
            Rect rect = f3.f18250a;
            SharedPreferences.Editor edit = launcher.getSharedPreferences("com.luutinhit.launcher6.prefs", 0).edit();
            edit.putBoolean(Launcher.USER_HAS_MIGRATED, true);
            edit.apply();
            launcher.showWorkspaceSearchAndHotseat();
            launcher.getWorkspace().post(new RunnableC1573f2(this, i7));
            return;
        }
        if (id == R.id.cling_dismiss_longpress_info) {
            launcher.getWorkspace().post(new RunnableC1573f2(this, i6));
        }
    }
}
