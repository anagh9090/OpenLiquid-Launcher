package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class QD {
    public static boolean a(AudioManager audioManager, YD yd) {
        AudioDeviceInfo[] audioDeviceInfoArr;
        int type;
        if (yd == null) {
            audioManager.getClass();
            audioDeviceInfoArr = audioManager.getDevices(2);
        } else {
            audioDeviceInfoArr = new AudioDeviceInfo[]{yd.f11037a};
        }
        AbstractC1323uu b2 = b();
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            type = audioDeviceInfo.getType();
            if (b2.contains(Integer.valueOf(type))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.gms.internal.ads.tu, com.google.android.gms.internal.ads.lu] */
    private static AbstractC1323uu b() {
        ?? abstractC0928lu = new AbstractC0928lu(4);
        Integer[] numArr = {8, 7};
        if (abstractC0928lu.f14369d != null) {
            for (int i6 = 0; i6 < 2; i6++) {
                abstractC0928lu.f(numArr[i6]);
            }
        } else {
            Ct.A(2, numArr);
            abstractC0928lu.e(abstractC0928lu.f13047b + 2);
            System.arraycopy(numArr, 0, abstractC0928lu.f13046a, abstractC0928lu.f13047b, 2);
            abstractC0928lu.f13047b += 2;
        }
        int i7 = AbstractC1230sp.f14158a;
        if (i7 >= 31) {
            Integer[] numArr2 = {26, 27};
            if (abstractC0928lu.f14369d != null) {
                for (int i8 = 0; i8 < 2; i8++) {
                    abstractC0928lu.f(numArr2[i8]);
                }
            } else {
                Ct.A(2, numArr2);
                abstractC0928lu.e(abstractC0928lu.f13047b + 2);
                System.arraycopy(numArr2, 0, abstractC0928lu.f13046a, abstractC0928lu.f13047b, 2);
                abstractC0928lu.f13047b += 2;
            }
        }
        if (i7 >= 33) {
            abstractC0928lu.f(30);
        }
        return abstractC0928lu.h();
    }
}
