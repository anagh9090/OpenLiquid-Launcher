package com.luutinhit.launcher6.util;

import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Message;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.f3;
import w3.n0;

/* loaded from: classes.dex */
public class WallpaperOffsetInterpolator extends BroadcastReceiver {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f19301l = new int[2];

    /* renamed from: a, reason: collision with root package name */
    public final Workspace f19302a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19303b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f19304c;
    public IBinder e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f19306f;

    /* renamed from: h, reason: collision with root package name */
    public int f19307h;

    /* renamed from: k, reason: collision with root package name */
    public IBinder f19310k;

    /* renamed from: d, reason: collision with root package name */
    public boolean f19305d = false;
    public final boolean g = true;

    /* renamed from: i, reason: collision with root package name */
    public int f19308i = Integer.MIN_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public int f19309j = Integer.MIN_VALUE;

    public WallpaperOffsetInterpolator(Workspace workspace) {
        this.f19302a = workspace;
        this.f19303b = f3.z(workspace.getResources());
        this.f19304c = new n0(workspace.getContext());
    }

    public final void a(IBinder iBinder) {
        this.e = iBinder;
        this.f19310k = null;
        this.f19308i = Integer.MIN_VALUE;
        this.f19309j = Integer.MIN_VALUE;
        Workspace workspace = this.f19302a;
        if (iBinder == null && this.f19305d) {
            workspace.getContext().unregisterReceiver(this);
            this.f19305d = false;
        } else if (iBinder != null && !this.f19305d) {
            if (f3.f18256i) {
                workspace.getContext().registerReceiver(this, new IntentFilter("android.intent.action.WALLPAPER_CHANGED"), 2);
            } else {
                workspace.getContext().registerReceiver(this, new IntentFilter("android.intent.action.WALLPAPER_CHANGED"));
            }
            onReceive(workspace.getContext(), null);
            this.f19305d = true;
        }
    }

    public final void b() {
        boolean z5;
        if (this.e != null) {
            Workspace workspace = this.f19302a;
            int childCount = workspace.getChildCount();
            if (childCount >= 4 && workspace.a1()) {
                childCount--;
            }
            int scrollX = workspace.getScrollX();
            int[] iArr = f19301l;
            c(scrollX, childCount, iArr);
            int i6 = this.f19307h;
            if (childCount != i6) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5 && this.e == this.f19310k && iArr[0] == this.f19308i && iArr[1] == this.f19309j) {
                return;
            }
            this.f19310k = this.e;
            this.f19308i = iArr[0];
            this.f19309j = iArr[1];
            n0 n0Var = this.f19304c;
            int i7 = 2;
            if (z5) {
                if (i6 > 0) {
                    i7 = 1;
                }
                this.f19307h = childCount;
                if (!this.f19306f) {
                    childCount = Math.max(4, childCount);
                }
                Message.obtain(n0Var, 4, childCount, 0, this.e).sendToTarget();
            } else {
                n0Var.removeMessages(2);
            }
            Message.obtain(n0Var, i7, iArr[0], iArr[1], this.e).sendToTarget();
        }
    }

    public final void c(int i6, int i7, int[] iArr) {
        int max;
        int i8;
        int i9;
        int i10;
        iArr[1] = 1;
        boolean z5 = this.g;
        boolean z6 = this.f19303b;
        if (!z5 && i7 > 1) {
            if (this.f19306f) {
                max = i7;
            } else {
                max = Math.max(4, i7);
            }
            if (z6) {
                i9 = i7 - 1;
                i8 = 0;
            } else {
                i8 = i7 - 1;
                i9 = 0;
            }
            Workspace workspace = this.f19302a;
            int O5 = workspace.O(i9);
            int O6 = workspace.O(i8) - O5;
            if (O6 <= 0) {
                iArr[0] = 0;
                return;
            }
            int L5 = (i6 - O5) - workspace.L(0);
            Rect rect = f3.f18250a;
            int max2 = Math.max(0, Math.min(L5, O6));
            int i11 = (max - 1) * O6;
            iArr[1] = i11;
            if (z6) {
                i10 = i11 - ((i7 - 1) * O6);
            } else {
                i10 = 0;
            }
            iArr[0] = ((i7 - 1) * max2) + i10;
            return;
        }
        iArr[0] = z6 ? 1 : 0;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z5;
        int max;
        if (WallpaperManager.getInstance(this.f19302a.getContext()).getWallpaperInfo() != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f19306f = z5;
        if (z5) {
            max = this.f19307h;
        } else {
            max = Math.max(4, this.f19307h);
        }
        Message.obtain(this.f19304c, 4, max, 0, this.e).sendToTarget();
    }
}
