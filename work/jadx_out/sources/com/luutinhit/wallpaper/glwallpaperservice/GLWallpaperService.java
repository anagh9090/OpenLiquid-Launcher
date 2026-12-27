package com.luutinhit.wallpaper.glwallpaperservice;

import android.service.wallpaper.WallpaperService;

/* loaded from: classes.dex */
public class GLWallpaperService extends WallpaperService {
    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        return new WallpaperService.Engine(this);
    }
}
