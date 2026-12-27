package com.luutinhit.launcherios.activity;

import android.widget.Toast;
import com.google.android.renderscript.R;
import w3.j0;

/* renamed from: com.luutinhit.launcherios.activity.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1686i implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20057k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ EditWidgetActivity f20058l;

    public /* synthetic */ RunnableC1686i(EditWidgetActivity editWidgetActivity, int i6) {
        this.f20057k = i6;
        this.f20058l = editWidgetActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditWidgetActivity editWidgetActivity = this.f20058l;
        switch (this.f20057k) {
            case 0:
                int i6 = EditWidgetActivity.f19730c0;
                editWidgetActivity.N();
                return;
            case 1:
                Toast.makeText(editWidgetActivity.f19732L, R.string.application_not_found, 1).show();
                return;
            case 2:
                Toast.makeText(editWidgetActivity.f19732L, R.string.application_not_found, 1).show();
                j0.A(editWidgetActivity.f19732L);
                return;
            default:
                editWidgetActivity.f19738R.setVisibility(8);
                editWidgetActivity.f19739S.clearAnimation();
                return;
        }
    }
}
