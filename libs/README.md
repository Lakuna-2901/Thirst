# libs - build-time dependencies whose repositories no longer exist

## Stub jars (compile-time only, system scope, never packaged)

- MVdWPlaceholderAPI-stub.jar - MVdWPlaceholderAPI (be.maximvdw) is
  defunct and its Maven repository is gone. This stub covers only the
  API surface Thirst uses (PlaceholderAPI.registerPlaceholder,
  PlaceholderReplacer, PlaceholderEvent). Sources in stub-src/be/.
  If the real MVdWPlaceholderAPI plugin is installed on a server, its
  own classes are used at runtime; the softdepend behaviour is
  unchanged.
- AutoUpdaterAPI-stub.jar - the original author's update library
  (com.gamerking195.dev.autoupdaterapi) was only ever distributed from
  the author's own repository, which no longer exists. The stub's
  Updater.update() is a no-op, so the built-in self-update path is
  inert. Sources in stub-src/com/.

## Yamler (vendored in libs-repo/, packaged into the jar)

Thirst's configuration system is built on Yamler
(net.cubespace.Yamler), whose repositories are also gone. The jars in
libs-repo/ were built by Lakuna from the original source
(github.com/Cube-Space/Yamler, commit dd1214f, version 2.4.0-SNAPSHOT)
with only build-level adaptations: a modern compiler plugin,
SnakeYAML 2.2 (the version Paper 1.21.1 bundles), the Paper 1.21.1
API as the compile target, ignoring the legacy block data byte in
the Block converter (Block.setData was removed from Bukkit), and
two SnakeYAML 2.x API adjustments in BaseConfigMapper
(Representer now needs a DumperOptions, and
CustomClassLoaderConstructor needs a LoaderOptions - the no-arg /
single-arg forms were removed in SnakeYAML 2.0 and the plugin
crashed with NoSuchMethodError before these fixes).
To rebuild the jars: clone Cube-Space/Yamler, apply the same
adaptations, then mvn -Dmaven.test.skip=true install for the
Yamler-Core and Yamler-Bukkit modules and copy the jars here.
The stub jars can be rebuilt from stub-src/ with javac against the
Paper 1.21.1 API jar and jar --create. Yamler itself carries no
license file in its repository; it is included with its behaviour
unmodified, as the dependency it always was for this plugin.

## Which Updater is which (rebuild/runtime notes)

Two different classes are both named `Updater`; do not confuse them.

- `me.gamerzking.core.updater.Updater` (used by Thirst.java and
  UpdateListener.java for the per-tick UpdateEvent) is **not** part of
  any stub jar. It is vendored source from the original Thirst
  repository itself, living in `src/main/java/me/gamerzking/`, and is
  compiled into the plugin jar like the rest of the plugin.
- `com.gamerking195.dev.autoupdaterapi.Updater` / `UpdateLocale`
  (used only by UtilUpdater) are the AutoUpdaterAPI stub above. The
  stub jar contains exactly the two classes whose sources are in
  stub-src/com/, nothing else. At runtime those classes are only
  touched by the `/thirst update` flow, which first downloads and
  loads the real PluginUpdater plugin (the AutoUpdaterAPI classes
  ship inside it) before calling `Updater.update()`.

Note that the stub jars themselves are not stored in the GitHub
repository (they are binary build artifacts); rebuild them from
stub-src/ as described above before running `mvn package` on a
fresh clone.
