package com.vasthread.imchineseversion;

import java.lang.reflect.Field;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XposedBridge;

public class XposedHook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            Class<?> clazz = XposedHelpers.findClass("miui.os.Build", lpparam.classLoader);

            // 找到字段
            Field field = clazz.getDeclaredField("IS_INTERNATIONAL_BUILD");
            field.setAccessible(true);
            // 设置新值
            field.set(null, false); // static 字段用 null，实例字段用实例对象
            XposedBridge.log("set IS_INTERNATIONAL_BUILD = false for " + lpparam.packageName);

        } catch (Throwable t) {
            XposedBridge.log("failed to set IS_INTERNATIONAL_BUILD: " + t);
        }
    }
}
