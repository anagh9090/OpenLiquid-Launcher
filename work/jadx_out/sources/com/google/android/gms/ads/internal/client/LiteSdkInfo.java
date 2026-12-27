package com.google.android.gms.ads.internal.client;

import B1.H0;
import B1.W;
import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* loaded from: classes.dex */
public class LiteSdkInfo extends W {
    public LiteSdkInfo(Context context) {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // B1.X
    public InterfaceC0247Aa getAdapterCreator() {
        return new BinderC1479ya();
    }

    @Override // B1.X
    public H0 getLiteSdkVersion() {
        return new H0("23.3.0", ModuleDescriptor.MODULE_VERSION, 242402000);
    }
}
