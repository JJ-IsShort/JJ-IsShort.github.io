{
  description = "shadow the hedgehog";

  inputs = {
      nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    };

  outputs = { self, nixpkgs }:
    let
      systems = [ "x86_64-linux" "aarch64-linux" ];
      forAllSystems = f:
        nixpkgs.lib.genAttrs systems (system: f nixpkgs.legacyPackages.${system});
    in {
      devShells = forAllSystems (pkgs:
        let jdk = pkgs.jdk21;
        in {
          default = pkgs.mkShell {
            packages = [
              jdk
              pkgs.nodejs_24
              (pkgs.clojure.override { inherit jdk; })
              pkgs.clojure-lsp
            ];

            JAVA_HOME = jdk.home;

            shellHook = ''
              export PATH="$PWD/node_modules/.bin:$PATH"
            '';
          };
        });
    };
}
