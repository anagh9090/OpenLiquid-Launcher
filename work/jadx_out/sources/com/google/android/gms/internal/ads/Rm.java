package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class Rm implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10009k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f10010l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f10011m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f10012n;

    public Rm(C1216sb c1216sb, String str, String str2) {
        this.f10009k = 2;
        this.f10010l = str;
        this.f10011m = str2;
        this.f10012n = c1216sb;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f10009k) {
            case 0:
                Vm vm = (Vm) this.f10010l;
                vm.getClass();
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "confirm");
                vm.K3(vm.f10713p, "rtsdc", hashMap);
                com.bumptech.glide.manager.e eVar = A1.r.f67A.e;
                Activity activity = (Activity) this.f10011m;
                activity.startActivity(eVar.u(activity));
                vm.L3();
                D1.b bVar = (D1.b) this.f10012n;
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
            case 1:
                Vm vm2 = (Vm) this.f10010l;
                vm2.getClass();
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "confirm");
                vm2.K3(vm2.f10713p, "dialog_click", hashMap2);
                vm2.M3((Activity) this.f10011m, (D1.b) this.f10012n);
                return;
            default:
                C1216sb c1216sb = (C1216sb) this.f10012n;
                DownloadManager downloadManager = (DownloadManager) c1216sb.f14095o.getSystemService("download");
                try {
                    String str = (String) this.f10010l;
                    String str2 = (String) this.f10011m;
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    downloadManager.enqueue(request);
                    return;
                } catch (IllegalStateException unused) {
                    c1216sb.q("Could not store picture.");
                    return;
                }
        }
    }

    public /* synthetic */ Rm(Vm vm, Activity activity, D1.b bVar, int i6) {
        this.f10009k = i6;
        this.f10010l = vm;
        this.f10011m = activity;
        this.f10012n = bVar;
    }
}
