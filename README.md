# PHBPlugin
 Um plug-in completo para o Arcturus Emulator e em constante atualizações.

# Comandos originais modificados
```
:about - Comando about modificado, traduzido e com informações de pico de usuários e quartos.
:empty - Comando de empty modificado, onde não apaga os raros ltd e gera suas moedas e diamantes antes de remover.
:userinfo - Comando de user info modificado, com informações dos pontos do premiar.
:invisible - Comando invisible modificado, onde você continuará invisível caso mude de quarto, só desativando através do comando.
:sit - Comando sit modificado com cooldown.
:userinfo - Comando de user info modificado, com informações dos pontos do premiar.
```
# Comandos de ferramentas
```
:buyroom - Comando de comprar quarto do Rosie, porém com verificação de tradeban.
:sellroom - Comando de vender quarto do Rosie, porém com verificação de tradeban.
:furnidata - Exibe informações do item.
:editaritem - Edita parâmetros da tabela items_base.
:ondeta - Exibe em que página do catálogo o item se encontra.
:dj - Informa através de uma notificação do tipo bubble a programação da rádio atual.
:aq - Abre o quarto atual.
:fq - Fecha o quarto atual.
:loteriacomprar - Compre um bilhete da loteria com esse comando.
:loteria - Liste, conte ou premie os participantes da loteria com esse comando.
:eventosoff - Desativa a capacidade de receber novos alertas de evento.
:eha - Alerta de evento através de websockets, que abre e fecha o quarto automaticamente.
:prefixo - Muda a tag que aparece antes do seu nome.
:prefixocor - Muda a cor da sua tag.
:nomecor - Muda a cor do seu nome.
:textocor - Muda a cor do texto.
:fakes - Mostra a lista de possíveis fakes, baseado na quantidade de contas logadas no mesmo endereço de IP.
:tp - Teletransporta o usuário especificado para a sua frente.
:tproom - Teletransporta todos os usuários do quarto para a sua frente.
:roompublic - Transforma o quarto atual em um quarto público.
:roomvideo - Exibe um vídeo no quarto, através de websockets.
:hotelvideo - Exibe um vídeo no hotel inteiro, através de websockets.
:roomimage - Exibe uma imagem no quarto, através de websockets.
:hotelimage - Exibe uma imagem no hotel inteiro, através de websockets.
:premiar - Premia um usuário com créditos, dá um emblema e adiciona um novo ponto.
:give - Dá moedas a um usuário.
:givepoints - Dá pontos a um usuário.
:coloradd - Através do websockets, abre uma imagem que auxilia pessoas com daltonismo.
:cataltd - Atualiza o catálogo e envia um alerta alertando de um novo raro disponível.
:bemvindo - Menciona um usuário desejando boas-vindas ao hotel.
:mudardono - Muda o dono de um quarto.
:pay - Paga um usuário.
:closedices - Fecha as dices ao seu redor.
:rolldice - Roda as dices ao seu redor.
:ra - Manda alerta para um determinado rank.
:staffson - Mostra uma lista com staffs online.
:userson - Mostra uma lista com os usuários online.
:inv - Vê o inventário do usuário mencionado.
:flaguser - Ativa ou desativa a troca de nome do usuário mencionado.
:builder - Comando tele que é ativado somente se o usuário for dono do quarto.
:blockcmd - Bloqueia um comando na sala. (há uma permissão para override).
:nitrar - Comando que habilita determinados ranks pré configurados a entrar automaticamente no quarto após o eventalert ser enviado.
:youtube [nome do video] - Pega o vídeo com o titulo correspondente, por meio da API v3 do Youtube. (configure sua api_key em emulator_settings).
:roomcooldown [segundos] - Ativa o cooldown de mensagens da sala. (há uma permissão para override).
:covid - Informações sobre o Coronavírus no Brasil, F.
:pontopromo - Dá um ponto de promoção ao usuário.
:giveachievement - Dá pontos de conquistas ao usuário.
:roomrandomuser - Sorteia um usuário aleatório no quarto.
:randomuser - Sorteia um usuário aleatório.
:onlines - Sussurra a quantidade de onlines e o pico.
:addvideo - Adiciona um vídeo à sua Playlist da Youtube TV.
:gerenciartv - Gerencia os vídeos de sua playlist da Youtube TV.
```

# Comandos divertidos
```
:afk - Dá efeito de ausente.
:amarrar - Amarra/Desamarra usuário, impedindo-o de andar e dando um efeito de cordas.
:bater - Bate em um usuário.
:beijar - Beija um usuário.
:abracar - Abraça um usuário.
:slime - Joga slime em um usuário.
:explodir - Explode um usuário.
:disablesex - Desativa a capacidade do usuário fazer sexo.
:sexo - Faz sexo com um usuário.
:lay - Faz o usuário deitar.
```

# Wireds
```
Efeitos:
WiredEffectCloseDices - Fecha dices selecionadas.
WiredEffectUserWalkToFurni - Faz o usuário andar até o mobi selecionado.
WiredEffectSendUserToRoom - Envia o usuário para o quarto espeficiado.
WiredEffectGiveUserDance - Faz o usuário dançar.
WiredEffectGiveUserEffect - Dá um efeito ao usuário.
WiredEffectGiveUserHanditem - Dá um item de mão ao usuário.
WiredEffectFreezeUserEffect - Congela o usuário.
WiredEffectSendUserVideoImage - Envia um vídeo ou imagem para o usuário, através de websockets.
WiredEffectGiveUserBadge - Dá um emblema ao usuário.
WiredEffectGiveUserFurni - Dá um mobi ao usuário.
WiredEffectGiveUserCredits - Dá créditos ao usuário.
WiredEffectGiveUserDuckets - Dá duckets ao usuário.
WiredEffectGiveUserDiamonds - Dá diamantes ao usuário.
WiredEffectGiveUserPoints - Dá pontos ao usuário.
PHBWiredEffectWhisper - Wired modificado, removido o código que faz com que a mensagem dita pelo wired seja reconhecida pelo wired ativador de fala.
WiredEffectFreezeUnfreezeUserEffect - Congela ou descongela o usuário.
WiredEffectLowerFurni - Abaixa a altura do mobi.
WiredEffectRaiseFurni - Aumenta a altura do mobi.
WiredEffectOpenHabboPages - Abre um alerta no estilo NUX.
WiredEffectRemoveBadge - Remove um emblema.
WiredEffectRemoveInventoryFurni - Remove um item do inventário.
WiredEffectShowBubbleAlert - Exibe um alerta em bolha.
WiredEffectToggleMoodlight - Acende ou apaga a luz do quarto.
WiredEffectGiveUserAchievement - Dá pontos de conquista ao usuário.
WiredEffectSetBodyRotation - Muda a rotação do usuário. (BETA)
WiredEffectSendAlert - Envia um alerta para o usuário.

Ativadores:
WiredTriggerDuploClickDistante - Executa os efeitos quando um dos mobis selecionados é clicado duas vezes, independente da distância. (BETA)
WiredTriggerHabboExitsRoom - Executa os efeitos quando um usuário sai do quarto.

Condições:
WiredConditionHabboIsAFK - Usuário ausente.
WiredConditionHabboIsNotAFK - Usuário não está ausente.
WiredConditionHabboIsDancing - Usuário está dançando.
WiredConditionNotHabboIsDancing - Usuário não está dançando.
WiredConditionMottoContains - Missão do usuário tem.
WiredConditionNotMottoContains - Missão do usuário não tem.
WiredConditionBattleBanzaiGameActive - Há um Battle Banzai ativo na sala.
WiredConditionNotBattleBanzaiGameActive - Não há um Battle Banzai ativo na sala.
WiredConditionFreezeGameActive - Há um Freeze ativo na sala.
WiredConditionNotFreezeGameActive - Não há um Freeze ativo na sala.
WiredConditionHabboHasCredits - Usuário tem créditos.
WiredConditionNotHabboHasCredits - Usuário não tem créditos.
WiredConditionHabboHasDiamonds - Usuário tem diamantes.
WiredConditionNotHabboHasDiamonds - Usuário não tem diamantes.
WiredConditionHabboHasDuckets - Usuário tem duckets.
WiredConditionNotHabboHasDuckets - Usuário não tem duckets.
WiredConditionHabboHasRank - Usuário tem rank.
WiredConditionHabboNotRank - Usuário não tem rank.
WiredConditionHabboOwnsFurni - Usuário é dono do mobi.
WiredConditionHabboNotOwnsFurni - Usuário não é dono do mobi.
WiredConditionHabboOwnsBadge - Usuário tem emblema.
WiredConditionNotHabboOwnsBadge - Usuário não tem emblema.
```

# Interações
```
InteractionArcas - Sistema de arcas, onde você pode definir ilimitados prêmios para a mesma e será dado um prêmio aleatório.
InteractionCorNome - Responsável por permitir compras de cores de nome pela loja.
InteractionCorPrefixo - Responsável por permitir compras de cores de prefixo pela loja.
InteractionLoteria - Responsável por permitir compra de bilhete de loteria pela loja.
InteractionPrefixo - Responsável por permitir compras de prefixo pela loja.
InteractionBotemPlanet - Planeta botem. (Botem é como se fosse o totem, porém com efeitos diferentes e configuráveis no emulator_settings).
InteractionBotemHead - Corpo do botem.
InteractionBotemLegs - Pés do botem.

```

# Funções extras
```
Sistema de prefixo, cor de nome, cor de prefixo e cor de texto personalizados.
Sistema de loteria através do catálogo ou por comando.
Cooldown de comandos com tempo em segundos configuráveis através da tabela emulator_settings.
Limite da feira livre configurável.
Correção do bug da roleta (foi adicionado um cooldown)
Nova permissão para staffs removerem mobis que não são deles em outros quartos. (acc_removermobis)
Alertas de compra de ltd configuráveis pela permissão "acc_hotel.alert.ltd.buy".
Nova tabela de logs de comandos staffs, que salva o quarto onde foi executado (phbcommandlogs).
Sistema de configurar quantidade de respeitos através do rank, em permissions (respects,respectspet).
Sistema de pico de usuários e quarto, onde é salvado na tabela "graficos_phbplugin" sendo possível criar um gráfico em seu HK.
Sistema de websockets aprimorado, onde verifica se usuário recebeu a mensagem enviada, e se não, faz 10 tentativas em um intervalo de 300ms para garantir que seja entregue.
Exibição da quantidade de respeitos recebidos no perfil do usuário.
Bloqueio na utilização da feira livre para quem está com tradeban.
Sistema anti-flop de comandos, caso o comando digitado não exista, ele retorna um sussurro e não mostra o comando que você digitou. (configurável através do emulator_settings).
Sistema de log de comandos staffs com informações do quarto.
Sistema de logs de feira livre.
Sistema de logs de remoção de mobis por staffs.
Sistema de bloqueio de comando no quarto.
Sistema de cooldown de mensagens em um quarto.
Sistema de logs de transações do comando pay.
A YoutubeTV está fixada, via websockets.
Uma nova permissão para proibir usuários staffs de apagarem qualquer quarto mesmo tendo a permissão de dono do quarto.
```

# Requisitos
```
MariaDB/MySQL 10.5.9+
```

# Compilando
``` 
Para compilar esse plugin, você deve usar a IDE IntelLij.
O seu emulador precisa ter o código do arquivo WiredTriggerType.java alterado para que você consiga compilar.
Baixe o código fonte do arcturus mais recente, substitua o arquivo WiredTriggerType.java pelo arquivo que está na pasta "Arquivos Hotel".
Compile ele e instale, use ele em seu hotel para que os Wireds Ativadores funcionem.
```

# Créditos
Contém partes de códigos dos plugins abaixo

[Fun Commands](https://git.krews.org/official-plugins/fun-commands)

[Rosie](https://git.krews.org/official-plugins/rosie)

[websocket-plugin](https://git.krews.org/skeletor/websocket-plugin)

[Veto](https://git.krews.org/official-plugins/veto)
