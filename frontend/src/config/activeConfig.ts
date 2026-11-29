import configs, { Config } from "./config";

const activeVersion = "simple";
export const fixedCardID = "CardSimpleMode0";

const activeConfig: Config = configs[activeVersion];

if (!activeConfig) {
  throw new Error(
    `Configuração não encontrada para a versão: ${activeVersion}`,
  );
}

export default activeConfig;
