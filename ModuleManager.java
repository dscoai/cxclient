package dev.cx.client.module;

import dev.cx.client.module.impl.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new Sprint());
        modules.add(new Speed());
        modules.add(new Flight());
        modules.add(new Fullbright());
        modules.add(new Esp());
        modules.add(new KillAura());
    }

    public List<Module> all() { return Collections.unmodifiableList(modules); }

    public void tick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }
}
