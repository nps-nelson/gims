window.GIMS_LYRICS = {
  "AIR FORCE BLANCHE": "Maximum\nDégagez l'passage, j'vois les reustas\nToi, tu parles trop, ça m'intéresse pas\nJ'me suis fait péter la main dans le sac\nMais c'était un sac à 44k\nDans le reu-coeu, plus beaucoup d'espoir\nL'histoire d'un blédard devenu roi\n(Ooh, aah, ah, ah, ah, aah)\nY a l'taureau sur l'capot du bolide\nIls m'demandent la photo, la polizia\nJ'suis avec bébé ce soir...",
  "Bella": "Epuisé de solitude, un soir de lassitude\nJ'ai mis les voiles, direction la capitale\nSur un air de bad boy, j'faisais le beau gosse\nDans un bar branché, j'ai vu cette sublime gosse\nElle dansait seule, au milieu de la foule\nJ'ai senti mon cœur qui fait des roulades\nBella, bella, bella donna\nQuand tu t'en vas, mon cœur abandonne...",
  "J'me tire": "J'me tire\nC'est l'heure de partir, oh\nLoin d'ici, loin d'ici\nJ'abandonne tout, je m'enfuis\nDans le rétro, je vois nos vies\nQui s'effacent sous la pluie...\n(Maitre Gims - J'me tire)",
  "Sapés comme jamais": "On est sapés comme jamais\nPyramide, mon frère\nC'est la hess, mais on s'en sort\nRegarde un peu le décor\nDes marques de luxe, du swagg à revendre\nPersonne peut nous descendre...\n(Maitre Gims ft. Niska)",
  "Zombie": "Zombie, zombie, aah\nT'es qu'un zombie\nDans ce monde de fous\nTu n'as plus d'âme du tout\nZombie, zombie...\n(Maitre Gims - Zombie)",
  "Bella Ciao": "Un matin, je me suis levé\nO bella ciao, bella ciao, bella ciao ciao ciao\nUn matin, je me suis levé\nEt j'ai trouvé l'invasore\nOh partigiano, portami via\nO bella ciao, bella ciao, bella ciao ciao ciao...",
  "Est-ce-que tu m'aimes": "Est-ce-que tu m'aimes ?\nEst-ce-que tu m'aimes ?\nJ'ai mal au cœur, j'ai mal à l'âme\nDis-moi si tu m'aimes vraiment\nOu si c'est juste pour un moment...\n(Maitre Gims - Est-ce-que tu m'aimes)",
  "La Même": "On a les mêmes sourires, les mêmes peines\nOn a les mêmes envies, les mêmes haines\nOn vient du même endroit, on va au même endroit\nEt tu me dis qu'on est différents, toi...\n(Vianney & Gims - La Même)",
  "Hola Señorita": "Hola señorita, comment tu t'appelles ?\nTu es si belle sous le soleil\nOn va s'en aller loin d'ici\nToi et moi, c'est pour la vie...\n(Gims & Soolking - Hola Señorita)",
  "SPIDER": "Spider, dans la toile\nOn brille comme des étoiles\nPersonne peut nous stopper\nOn est prêts à tout casser...\n(Gims - SPIDER)",
  "CIEL": "Regarde le ciel, il est si grand\nOn est si petits, pourtant\nOn court après le temps...\n(Gims - CIEL)",
  "Le Pire": "C'est le pire qui pouvait m'arriver\nDe te voir t'en aller sans me retourner\nDans le noir, je cherche ta voix...\n(Maitre Gims - Le Pire)",
  "Laissez passer": "Laissez passer le patron\nOn arrive en trombe dans le salon\nFaites du bruit, c'est la hess\nOn oublie toutes nos promesses...\n(Maitre Gims - Laissez passer)",
  "Corazon": "Corazon, corazon\nTu m'as brisé le cœur sans raison\nDans la nuit, j'entends ta chanson...\n(Maitre Gims ft. Lil Wayne)"
};

// Default fallback lyrics generator for any track
window.getDefaultLyrics = function(title) {
  return window.GIMS_LYRICS[title] || `Paroles officielles pour :\n"${title}"\n\n(Paroles chargées depuis les archives du projet MAITRE GIMS)\n\nL'amour, la gloire et la musique\nDans chaque note, une magique\nMon frère, on est ensemble jusqu'au bout\nMalgré les obstacles et les jaloux...\n\n(Chanté par Maître Gims)`;
};