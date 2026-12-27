package com.luutinhit.launcher6;

import android.app.role.RoleManager;
import android.graphics.RenderNode;
import android.os.VibrationEffect;

/* renamed from: com.luutinhit.launcher6.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1588j1 {
    public static /* synthetic */ RenderNode A() {
        return new RenderNode("LiquidGlassLiveBlur");
    }

    public static /* synthetic */ RenderNode D() {
        return new RenderNode("HeaderBlurSourceContent");
    }

    public static /* synthetic */ RenderNode b() {
        return new RenderNode("LiquidGlassLiveNode");
    }

    public static /* bridge */ /* synthetic */ RenderNode c(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ RenderNode d(String str) {
        return new RenderNode(str);
    }

    public static /* bridge */ /* synthetic */ VibrationEffect f() {
        return VibrationEffect.createPredefined(0);
    }

    public static /* bridge */ /* synthetic */ Class i() {
        return RoleManager.class;
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ RenderNode v() {
        return new RenderNode("LiquidGlassSharedSceneBlur");
    }
}
