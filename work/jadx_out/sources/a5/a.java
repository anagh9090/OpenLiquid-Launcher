package a5;

import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.media.MediaCodecInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ RenderNode b() {
        return new RenderNode("DragLayerFolderBackdrop");
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e(int i6, int i7, int i8) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i6, i7, i8);
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ void h() {
    }

    public static /* bridge */ /* synthetic */ void j(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    public static /* bridge */ /* synthetic */ void k(RenderNode renderNode) {
        renderNode.setAlpha(1.0f);
    }

    public static /* bridge */ /* synthetic */ void l(RenderNode renderNode, int i6, int i7) {
        renderNode.setPosition(0, 0, i6, i7);
    }

    public static /* bridge */ /* synthetic */ boolean q(RenderNode renderNode) {
        return renderNode.hasDisplayList();
    }

    public static /* synthetic */ RenderNode v() {
        return new RenderNode("DragLayerFolderMidBlurredBackdrop");
    }
}
